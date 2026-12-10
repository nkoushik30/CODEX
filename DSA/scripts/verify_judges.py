#!/usr/bin/env python3
"""Compile duplicate judge names in separate outputs, with bounded parallel workers."""
from concurrent.futures import ThreadPoolExecutor
from pathlib import Path
import os
import subprocess
import sys
import tempfile

PRIMARY_NAMES = {'Solution', 'Trie', 'WordDictionary', 'NumMatrix', 'NumArray', 'LRUCache', 'LFUCache',
                 'MyLinkedList', 'MinStack', 'MyQueue', 'MyStack', 'MyCircularQueue',
                 'MyCircularDeque', 'Codec', 'BSTIterator', 'MedianFinder',
                 'KthLargest', 'RandomizedSet'}
TREE = 'class TreeNode { int val; TreeNode left,right; TreeNode(int val){this.val=val;} }\n'
LIST = 'class ListNode { int val; ListNode next; ListNode(int val){this.val=val;} }\n'
RANDOM = 'class Node { int val; Node next,random; Node(int val){this.val=val;} }\n'
MULTILEVEL = 'class Node { int val; Node prev,next,child; Node(int val){this.val=val;} }\n'


def main():
    arguments = sys.argv[1:]
    handbook, build = Path(arguments.pop(0)), Path(arguments.pop(0))
    example_count = int(arguments.pop(0))

    def command_group():
        count = int(arguments.pop(0))
        result = arguments[:count]
        del arguments[:count]
        return result

    compiler, flags, java = command_group(), command_group(), command_group()
    if arguments or not compiler or not java:
        raise ValueError('unexpected compiler/runtime arguments')
    jobs = int(os.environ.get('DSA_JUDGE_JOBS', '2'))
    if not 1 <= jobs <= 8:
        raise ValueError('DSA_JUDGE_JOBS must be an integer from1through8')
    solutions = sorted(path for path in handbook.rglob('*.java')
                       if 'leetcode-solutions' in path.parts and path.stem in PRIMARY_NAMES)

    def run(solution):
        problem = solution.parent.name
        isolated = Path(tempfile.mkdtemp(prefix=f'judge-{problem}.', dir=build))
        sources = []
        for name, content in [('TreeNode.java', TREE), ('ListNode.java', LIST)]:
            path = isolated / name
            path.write_text(content)
            sources.append(str(path))
        if problem in ('138', '430'):
            path = isolated / 'Node.java'
            path.write_text(RANDOM if problem == '138' else MULTILEVEL)
            sources.append(str(path))
        sources.append(str(solution))
        check = solution.parent / 'JudgeChecks.java'
        if check.is_file():
            sources.append(str(check))
        compiled = subprocess.run(compiler + flags + ['-d', str(isolated)] + sources,
                                  stdout=subprocess.PIPE, stderr=subprocess.STDOUT, text=True)
        output = compiled.stdout
        if compiled.returncode:
            return False, False, False, f'FAILED compile: {solution}\n{output}'
        if check.is_file():
            tested = subprocess.run(java + ['-cp', str(isolated), 'JudgeChecks'],
                                    stdout=subprocess.PIPE, stderr=subprocess.STDOUT, text=True)
            output += tested.stdout
            if tested.returncode:
                return False, True, False, f'FAILED interface: {solution}\n{output}'
        return True, True, check.is_file(), output

    passed = compiled_count = interface_count = 0
    with ThreadPoolExecutor(max_workers=jobs) as executor:
        # map emits results in catalog order; worker completion does not reorder the report.
        for success, compiled, tested, output in executor.map(run, solutions):
            passed += int(success)
            compiled_count += int(compiled)
            interface_count += int(tested)
            if output:
                print(output, end='' if output.endswith('\n') else '\n', flush=True)
    if passed != len(solutions):
        print(f'Judge validation FAILED: {passed}/{len(solutions)} adapters passed; '
              f'{compiled_count} compiled; {interface_count} interfaces passed', file=sys.stderr)
        return 1
    print(f'Standalone examples compiled and executed: {example_count}; '
          f'isolated judge wrappers compiled: {compiled_count}')
    print(f'Adapter interface programs executed: {interface_count}; parallel workers: {jobs}')
    return 0


if __name__ == '__main__':
    raise SystemExit(main())
