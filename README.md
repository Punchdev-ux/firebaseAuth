Step 1: Clone the Repository
Open your terminal or command prompt and clone this repository to your local machine:
git clone https://github.com/Punchdev-ux/firebaseAuth.git

Step 2: Set Up Your Firebase Project
This app requires a Firebase project to handle authentication.
Go to the Firebase Console.
Click "Add project" and give your project a name (e.g., "FirebaseAuthDemo").  Follow the on-screen instructions.
Once your project is created, you need to add an Android app to it.
Click the Android icon (</>) on the project overview page.
You will be asked for a Package name. Open the app/build.gradle.kts file in the cloned Android Studio project and find the applicationId. Copy and paste it into the Firebase setup form.
Give the app a nickname (optional) and click "Register app".
Download the google-services.json file. Firebase will prompt you to download this configuration file.
Add the file to your project:
Switch to the Project view in Android Studio (from the default "Android" view).
Navigate to the app/ directory.
Drag and drop the google-services.json file you just downloaded into this app/ directory.
![Location of google-services.json](https://firebase.google.com/docs/android/images/firebase-console-project-view.png)

Step 3: Enable Email/Password Authentication
For the login and registration to work, you must enable this sign-in method in your Firebase project.
In the Firebase Console, go to the Authentication section (from the left-hand menu).
Click on the "Sign-in method" tab.
Find "Email/Password" in the list, click it, and enable it.
Click "Save".

Step 4: Build and Run the App
You are now ready to run the application.
Open the cloned repository folder in Android Studio.
Let Android Studio sync the Gradle files. This may take a few moments.
Select an emulator or connect a physical Android device.
Click the "Run" button (the green play icon) at the top of Android Studio.
The app will now build and install on your selected device, and you can test the full registration and login flow
