# Linux and Git for Java Engineers interview questions and answers

1. **Question:** What is working tree?
   **Answer:** Checked-out files and local modifications.

2. **Question:** What is Git index?
   **Answer:** Staging area for next commit snapshot.

3. **Question:** What does git revert do?
   **Answer:** Creates a new commit applying inverse changes.

4. **Question:** What does reset do?
   **Answer:** Moves branch reference and may change index/working tree.

5. **Question:** What is reflog?
   **Answer:** Local record of recent reference movements.

6. **Question:** Why not rebase shared commits?
   **Answer:** It rewrites commit identities and disrupts collaborators.

7. **Question:** What does SIGTERM do?
   **Answer:** Requests graceful process termination.

8. **Question:** What does SIGKILL do?
   **Answer:** Forcibly terminates without cleanup handler.

9. **Question:** What is umask?
   **Answer:** Mask that removes default permission bits on new files.

10. **Question:** Why dedicated service user?
   **Answer:** Limits privilege and isolates file/process access.

11. **Question:** What are inodes?
   **Answer:** Filesystem metadata objects; inode exhaustion can block creation despite free bytes.

12. **Question:** What is file descriptor?
   **Answer:** Process handle to open file/socket/pipe resource.

13. **Question:** Why use lsof?
   **Answer:** Inspect open files and sockets by process.

14. **Question:** What is pipefail?
   **Answer:** Pipeline reports failure if a component command fails.

15. **Question:** Why quote shell variables?
   **Answer:** Prevent word splitting and glob expansion.

16. **Question:** Is gitignore retroactive?
   **Answer:** No, already tracked files remain tracked.

17. **Question:** What is fast-forward merge?
   **Answer:** Moves branch pointer when target history contains source linearly.

18. **Question:** How treat merge conflict?
   **Answer:** Resolve both intent and content, then run checks.

19. **Question:** What is least privilege?
   **Answer:** Grant only required access for task and duration.

20. **Question:** Why avoid secrets in argv?
   **Answer:** Process inspection/logging may expose arguments.

21. **Question:** What does ss show?
   **Answer:** Socket state and listening/network endpoints.

22. **Question:** What can fill disk besides files?
   **Answer:** Deleted-but-open files, logs, container layers or inode exhaustion.

23. **Question:** Why checksum artifact?
   **Answer:** Verify identity/integrity of deployed build.

24. **Question:** What should incident capture include?
   **Answer:** Timestamp, command, environment/version and secure evidence location.

25. **Question:** What is staged diff?
   **Answer:** Changes selected for next commit.
