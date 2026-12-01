1. The `DigitalProductTest`, `ProductServiceTest` and `InMemoryProductRepositoryTest` classes test discount validation, service operations and repository functionality, including valid and invalid inputs.

2. The repository is mocked in `ProductServiceTest` to isolate the service logic, so a failing test helps identify problems in the service rather than the actual repository implementation.

3. The coverage report showed **71% methods, 53% lines** coverage for `ProductService`, while `GlobalExceptionHandler` remains untested.