/*
 * Project Two: Airgead Banking Investment Calculator
 * Course: CS-210 Programming Languages
 *
 * Purpose:
 * This file contains the implementation of the
 * InvestmentCalculator class. It performs user input,
 * data validation, report generation, and compound
 * interest calculations based on user-provided values.
 *
 * Author: John Brooks
 * Date: November 28, 2026
 */


#include <iostream>
#include <iomanip>
#include <string>
#include "InvestmentCalculator.h"

using namespace std;

// Constructor initializes all investment values
InvestmentCalculator::InvestmentCalculator() {
	m_initialInvestment = 0.0;
	m_monthlyDeposit = 0.0;
	m_annualInterest = 0.0;
	m_numberOfYears = 0;
}

// Display current investment information 
void InvestmentCalculator::displayInputMenu() const {
	const int BORDER_WIDTH = 42;

	cout << endl;
	cout << string(BORDER_WIDTH, '*') << endl;
	cout << string(12, '*')
		<< " Data Input "
		<< string(18, '*')
		<< endl;
	cout << string(BORDER_WIDTH, '*') << endl;

	cout << "Initial Investment Amount: $" << m_initialInvestment << endl;
	cout << "Monthly Deposit: $" << m_monthlyDeposit << endl;
	cout << "Annual Interest: " << m_annualInterest << "%" << endl;
	cout << "Number of Years: " << m_numberOfYears << endl;

	cout << "\nPress Enter to continue..." << endl;

}

// Gather investment information from the user
void InvestmentCalculator::getUserInput() {
	cout << "Initial Investment Amount: ";
	cin >> m_initialInvestment;

	while (m_initialInvestment < 0) {
		cout << "Please enter a positive investment amount: ";
		cin >> m_initialInvestment;
	}

	cout << "Monthly Deposit: ";
	cin >> m_monthlyDeposit;

	while (m_monthlyDeposit < 0) {
		cout << "Please enter a positive monthly deposit: ";
		cin >> m_monthlyDeposit;
	}

	cout << "Annual Interest (%): ";
	cin >> m_annualInterest;

	while (m_annualInterest < 0) {
		cout << "Please enter a positive interest rate: ";
		cin >> m_annualInterest;
	}

	cout << "Number of Years: ";
	cin >> m_numberOfYears;

	while (m_numberOfYears <= 0) {
		cout << "Please enter a number greater than zero: ";
		cin >> m_numberOfYears;
	}

}

// Calculate yearly balances without monthly deposits 
void InvestmentCalculator::displayReportWithoutDeposits() const {
	double balance = m_initialInvestment;
	double yearlyInterest = 0.0;
	double monthlyInterest = 0.0;

	cout << endl;
	cout << "Balance and Interest Without Additional Monthly Deposits"
		<< endl;
	const int BORDER_WIDTH = 56;
	cout << string(BORDER_WIDTH, '-') << endl;

	cout << left
		<< setw(10) << "Year"
		<< "$" << setw(24) << "Year End Balance"
		<< "$" << setw(24) << "Year End Earned Interest"
		<< endl;
	cout << string(56, '-') << endl;

	for (int year = 1; year <= m_numberOfYears; ++year) {
		yearlyInterest = 0.0;

		for (int month = 1; month <= 12; ++month) {
			monthlyInterest =
				balance * ((m_annualInterest / 100.0) / 12.0);
			balance += monthlyInterest;
			yearlyInterest += monthlyInterest;
		}

		cout << fixed << setprecision(2);

		cout << left
			<< setw(10) << year
			<< "$" << setw(24) << balance
			<< "$" << setw(24) << yearlyInterest
			<< endl;
	}

}

// Calculate yearly balances with monthly deposits
void InvestmentCalculator::displayReportWithDeposits() const {
	double balance = m_initialInvestment;
	double yearlyInterest = 0.0;
	double monthlyInterest = 0.0;

	const int REPORT_WIDTH = 60;

	cout << endl;
	cout << "Balance and Interest With Additional Monthly Deposits" << endl;
	cout << string(REPORT_WIDTH, '=') << endl;

	cout << left
		<< setw(10) << "Year"
		<< "$" << setw(24) << "Year End Balance"
		<< "$" << setw(24) << "Year End Earned Interest"
		<< endl;
	cout << string(REPORT_WIDTH, '-') << endl;

	for (int year = 1; year <= m_numberOfYears; ++year) {
		yearlyInterest = 0.0;

		for (int month = 1; month <= 12; ++month) {
			balance += m_monthlyDeposit;

			monthlyInterest =
				balance * ((m_annualInterest / 100) / 12.0);
			balance += monthlyInterest;
			yearlyInterest += monthlyInterest;
		}

		cout << fixed << setprecision(2);

		cout << left
			<< setw(10) << year
			<< "$" << setw(24) << balance
			<< "$" << setw(24) << yearlyInterest
			<< endl;
	}
}
