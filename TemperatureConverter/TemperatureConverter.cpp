/*
 * Name: John Brooks
 * Course: CS 210 Programming Languages
 * Assignment: 5-2 Working With Files
 *
 * File: TemperatureConverter.cpp
 *
 * Description:
 * This program reads city temperature data from the file
 * "FahrenheitTemperature.txt". It converts each temperature from
 * Fahrenheit to Celsius using the formula:
 *
 *     Celsius = (Fahrenheit - 32) * 5 / 9
 *
 * The converted data is then written to a new file named
 * "CelsiusTemperature.txt". Both the city name and converted
 * temperature are stored in the output file.
 *
 * Input File:
 *     FahrenheitTemperature.txt
 *
 * Output File:
 *     CelsiusTemperature.txt
 */



#include <iostream>
#include <fstream>
#include <string>
#include <iomanip>

using namespace std;

int main() {
    ifstream inputFile("FahrenheitTemperature.txt");

    // Open input file
    if (!inputFile) {
        cout << "Error opening FahrenheitTemperature.txt" << endl;
        return 1;
    }

    // Open output file
    ofstream outputFile("CelsiusTemperature.txt");
    if (!outputFile) {

    string city;
    int fahrenheit;
    double celsius;

	// Read temperatures, convert to Celsius, and write to output file
    while (inputFile >> city >> fahrenheit) {
        celsius = (fahrenheit - 32) * 5.0 / 9.0;
        outputFile << city << " " << fixed << setprecision(2) << celsius << endl;
    }

    inputFile.close();
    outputFile.close();

    cout << "Temperature conversion complete." << endl;

    return 0;
}