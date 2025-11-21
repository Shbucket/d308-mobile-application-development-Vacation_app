## Vacation Planner Android App

This is a university project designed to teach Android mobile development using the Android Software Development Kit (SDK). Throughout the project, I gained experience in:

    * Installing and using the Android SDK.

    * Building an Android mobile application with a graphical user interface (GUI).

    * Implementing responsive design.

    * Performing CRUD (Create, Read, Update, Delete) operations.

    * Deploying an Android application, including generating a signed APK.

    * The app provides the following functionality:

    * Create a planner to schedule vacations and associated excursions.

    * Manage vacation and excursion dates, including notifications.

    * Share vacation details with others.

    * Generate a signed APK and user guide for app deployment.

    * This signed APK is deployed for Android API Level 26 and above, with a target SDK of API Level 36 (Android 15).

## Getting Started

## Clone the Project
`git clone https://github.com/Shbucket/d308-mobile-application-development-Vacation_app`
##  Open in IDE
Open the project in `Android Studio (recommended version: Otter)`.
## Run the App

 * Run the application using an Android emulator or a physical Android device via a wired/wireless connection.

## Usage Instructions
## Home Screen

* Click the `Vacation Planner` button to navigate to the `Vacation List` page, where all added vacations are displayed.

## Adding Sample Data

* Click the three-dot menu in the top-right corner and select `Add Sample Data`.

* Navigate back to the Home Page and click `Vacation Planner` to view the sample data.
(Note: automatic refresh is planned for future updates.)

## Adding a Vacation

1. On the `Vacation List` page, click the floating action button (+) in the bottom-right corner.

2. Enter the following details on the `Vacation Details` page:

   * Vacation Title

   * Hotel Name

   * Start Date

   * End Date

3. Save the vacation:

   * Click the three-dot menu in the top-right corner.

   * Select `Save Vacation`.

4. All associated excursions will be displayed under the vacation information.

## Vacation Alerts

* To set notifications for the vacation:

    * Open the three-dot menu and select `Alert Start, Alert End,` or `Alert Full`.

    * Notifications will trigger on the vacation's start date, end date, or both.

## Sharing Vacation Details

Click the three-dot menu and select `Share`.

Choose your preferred sharing method to send vacation and excursion information.

## Updating a Vacation

From the `Vacation List`, select the desired vacation.

Update the information as needed.

Save changes via the three-dot menu `(Save Vacation)`.

## Deleting a Vacation

From the `Vacation List`, select the vacation.

Open the three-dot menu and select `Delete Vacation`.

`Validation`: A vacation's end date must occur after its start date.

## Adding an Excursion

1. On the `Vacation Details` page of the desired vacation, click the floating action button (+) in the bottom-right corner.

2. Enter the excursion information on the `Excursion Details` page:

 * Excursion Title

* Excursion Date

3. Save the excursion:

* Click the three-dot menu and select `Save Excursion`.

## Excursion Alerts

* To set a notification for the excursion, click the three-dot menu and select `Set Alert`.

* The notification will trigger on the excursion's date.

`Validation`: An excursion's date must fall within the vacation's start and end dates.

This application provides a complete interface for planning and managing vacations and excursions, with robust validation, notifications, and sharing capabilities.