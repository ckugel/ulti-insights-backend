# Security
- [ ] Validate inputs that make Database Calls
- [ ] Use environment variables for important data

# Functional
- [ ] Add SECURE endpoints that we can use to add data to the database (should maybe be a different process entirely?
 -- maybe oath is needed for them
 - [ ] There should be endpoints that allow for changing the data in the database. These endpoints should be secured and offer full CRUDL. This is just for loading in data from other trusted sources. This should not be accessible to just anyone. If it would be better to be implemented with a separate process that connects to the same database we use. Simply make a file and put in it the plan going forward, then do not change the code if taking that route. Think through these instructions before doing anything like that.

# Low hanging fruit
- [ ] Update dependencies
- [ ] Incorporate static analysis tools

# Tests
- [ ] Unit tests
- [ ] Integration tests
