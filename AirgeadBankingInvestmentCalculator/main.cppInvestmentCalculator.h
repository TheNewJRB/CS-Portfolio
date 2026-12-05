/*
 * Project Two: Airgead Banking Investment Calculator
 * Course: CS-210 Programming Languages
 *
 * Purpose:
 * This header file declares the InvestmentCalculator class.
 * The class stores investment information and provides
 * functions for user input, data display, and investment
 * growth calculations with and without monthly deposits.
 *
 * Author: John Brooks
 * Date: November 28, 2026
 */

#ifndef INVESTMENT_CALCULATOR_H_
#define INVESTMENT_CALCULATOR_H_


class InvestmentCalculator {
public:
	InvestmentCalculator();

	void displayInputMenu() const;
	void getUserInput();

	void displayReportWithoutDeposits() const;
	void displayReportWithDeposits() const;


private:
	double m_initialInvestment;
	double m_monthlyDeposit;
	double m_annualInterest;
	int m_numberOfYears;
};

#endif // INVESTMENT_CALCULATOR_H_



