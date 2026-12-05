/*
 * Project Two: Airgead Banking Investment Calculator
 * Course: CS-210 Programming Languages
 *
 * Purpose:
 * This file contains the main driver function for the Airgead Banking
 * Investment Calculator. The program collects user investment data,
 * displays investment information, generates annual growth reports,
 * and allows users to perform multiple investment calculations.
 *
 * Author: John Brooks
 * Date: November 28, 2026
 */



#include <iostream>
#include "InvestmentCalculator.h"

	using namespace std;

int main() {
	char choice;

	do {
		InvestmentCalculator investment;

		investment.getUserInput();

		investment.displayInputMenu();

		cin.ignore();
		cin.get();

		investment.displayReportWithoutDeposits();

		investment.displayReportWithDeposits();

		cout << "\nWould you like to perform another calculation? (Y/N): ";
		cin >> choice;
	} while (choice == 'Y' || choice == 'y');
	cout << "\nThank you for using Airgead Banking!" << endl;

	return 0;
}

