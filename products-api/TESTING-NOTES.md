# Testing Notes

The `DigitalProductTest`, `ProductServiceTest`, and `InMemoryProductRepositoryTest` classes test price validation, discount boundaries, service operations, exception handling, and repository functionality, with all 18 tests passing successfully.

In `ProductServiceTest`, `ProductRepository` is mocked to test the service independently of the actual storage implementation, ensuring that test failures help identify issues in the service logic rather than the repository.

The IntelliJ coverage report showed 75% line coverage for the displayed classes, but individual coverage for `ProductService` and `InMemoryProductRepository` could not be confirmed, leaving their coverage as an area for further verification.