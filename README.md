# WaterWize Project Overview

WaterWise is an app that offers comprehensive monitoring of water quality in both natural water bodies and industrial wastewater outputs.

### Overview

The project is set up as 4 separate docker containers (front end, back end, database, and a python application to fetch data for the database). You will need to [have docker installed](https://www.docker.com/products/docker-desktop/) and set up your development environment so that you can attach to a docker container and develop without having to constantly restart the container.

- **Description**:
  - Analyze Multiple Datasets: The app integrates datasets covering stream water quality, inland lake water quality, and industrial wastewater discharge to present a holistic view of the health of water bodies.
  - Pinpoint Industrial Impact: The app correlates industrial wastewater discharge with water quality data to uncover areas where industrial activity may be contributing to the degradation of water ecosystems. This allows users to identify potential pollution hotspots.
  - Actionable Insights for Decision Making: Equipped with interactive dashboards and custom reporting, the app enables environmental authorities, researchers, and industries to make informed decisions on compliance, wastewater management, and environmental protection.

### Key Features

- **Datasets**:
  - Stream water quality
  - Inland lake water quality
  - Industrial wastewater

## Build Tools

Gradle is the build tool used for the spring boot portions of this project. Gradle on the command line to perform build and testing tasks.

ESBuild is the bulid tool used for typescript that is used for portions of this project.

For more information on build tools, refer to [Toflows's documentation.](https://gitlab.socs.uoguelph.ca/groups/cis3760f24/toflow/-/wikis/home)

## Branching and Merging

Pushes to the main branch are disabled. Developers should make a branch for the issue they are working on and merge the branch when the issue is complete. Merged branches may be deleted. A code review is required in order to merge a branch.

Refer to Toflows's [documentation](https://gitlab.socs.uoguelph.ca/groups/cis3760f24/toflow/-/wikis/Developers-Section) on coding standards, code reviews and merge requests.

## Testing

All changes to the codebase much be thoroughly tested, both manual testing and unit tests. All merge requests must have unit tests that are developed by the developers responsible for the changes made to maintain code quality.

## Deploy

This application is deployed on Toflow's server. This is the link to the [server](https://toflow.socs.uoguelph.ca/).
You will deploy this project on your group's server. Sprints will be graded from the version on the server. You may not use the server for development. It is deployment only.
