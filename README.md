# Ai-assisted-career-and-skill-recommendation-system
This is the repository for our group project alongside Leo Brown and Kabanshi Kabalata.
All versions files will be stored here, with the final source file being created at the end. 
Please don't delete and remove previous branches or deposits, as future branches may not work. 
Feel free to work on various branches and improve the source code.

The submitted file was intended to be the Maven Build I was working on migrating the existing files to.
Instead some a version of this CLI and Half migrated JavaFX app were submitted.

The main branch I am adapting to SQlite and will be the same as the JavaFx Application I submitted.

## Flow
FXML into Controller ALL within Visuals Package.

Controller into Verification Service Visuals Package into Service Package.

Service into Student or Career Service Package into Session Package.

Session Returns to UserService Session Package to Service Package.

UserService into Student or Career Implementations Service Package to Database Package

[JavaFX UI / FXML] ──► [Controller] ──► [Service] ──► [Session]──► [Implementation(JDBC)]──► [Postgresql Database]

