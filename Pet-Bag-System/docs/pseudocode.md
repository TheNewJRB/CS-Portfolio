# Pet Check-In Pseudocode
## Overview
This document outlines the logical workflow for the Pet BAG check-in process. The pseudocode demonstrates input validation, boarding space availability checks, data collection, and service selection before implementation in code.

## Pet Check-In Process

BEGIN

    DISPLAY "Welcome to Pet BAG Check-In System"

    INPUT petType

    IF petType != "dog" AND petType != "cat" THEN
        DISPLAY "Only Dogs or Cats are accepted."
        END
    ENDIF

    IF petType == "dog" THEN
        IF dogSpacesAvailable == 0 THEN
            DISPLAY "No dog spaces available."
            END
        ENDIF
    ELSE
        IF catSpacesAvailable == 0 THEN
            DISPLAY "No cat spaces available."
            END
        ENDIF
    ENDIF

    INPUT petName
    INPUT petAge
    INPUT ownerName
    INPUT checkInDate
    INPUT daysStaying

    IF petType == "dog" THEN
        INPUT petWeight
    ENDIF

    DISPLAY "Does the pet have special needs? (yes or no)"
    INPUT specialNeedsAnswer

    IF specialNeedsAnswer == "yes" THEN
        INPUT specialNeedsDescription
    ELSE
        specialNeedsDescription = "None"
    ENDIF

    IF petType == "dog" AND daysStaying >= 2 THEN
        DISPLAY "Would you like to add grooming? (yes or no)"
        INPUT groomingAnswer
    ELSE
        groomingAnswer = "no"
    ENDIF

    ASSIGN available boarding space

    DISPLAY "Confirm check-in? (yes or no)"
    INPUT confirmCheckIn

    IF confirmCheckIn == "yes" THEN
        SAVE pet information
        MARK assigned space as occupied
        DISPLAY "Check-in successful."
    ELSE
        DISPLAY "Check-in canceled. No information saved."
    ENDIF

END

## Skills Demonstrated
- Algorithm design
- Process modeling
- Input validation
- Decision logic
- Software planning
- Object-oriented application design
