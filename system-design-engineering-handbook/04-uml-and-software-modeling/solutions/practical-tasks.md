# UML practical answers

1. Show user/admin actors and booking, identity and notification dependencies with named protocols.
2. Separate deployable/runtime units and owned data; don't imply one box equals one class.
3. Show Booking ID/status transitions and repository optimistic version contract.
4. Add guest-to-booking one-to-many, value IDs and aggregate ownership only where required.
5. Include request key, DB transaction, lost response, retry lookup and original result.
6. Enumerate pending/confirmed/cancelled and invalid cross-terminal transitions.
7. Mark TLS, identity provider and trusted/untrusted zones.
8. Solid request arrow for sync; message/event arrow to worker for async, with durability boundary.
9. Label as-is/to-be, assumptions, owner and revision date.
10. Keep the smallest view that answers the design question.
11. Associate key decisions/requirements with measurable test/monitoring links.
12. Use target renderer; verify syntax, layout, labels and links.
