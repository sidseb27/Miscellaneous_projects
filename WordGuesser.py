# Name: Sidharth Sebastian
# Date: 7/18/2024
# File: WordGuesser.py
# Description: Players try and guess all of the letters in a secret word. As they guess correctly, 
# letters are revealed in the secret word. However, players can only guess an incorrect letter ve 
# times. If the user guesses the secret word in time, then they won, otherwise they lost.
import random

# Answer: The master_list stores all the answers of the program.
master_list = ['no','go','my','hawk','solo','john','jazz','nonplussed']

# Process: get_option is defined as a function in the program and act like the menu for the user.
def get_option():

    # Output: The program will ouput the menu give the player an option to play the game, to see 
    # the instruction, or quit.
    print("                     Welcome to Word Guesser                        ")
    print("-------------------------------Menu---------------------------------")
    print("                        0. Play the game                            ")
    print("                     1. Display Instructions                        ")
    print("                            2. Quit                                 ")

    # Input: The user will input the given choice which leads the program  to activate the functions
    # play_game() or display_instructions().
    option = input("Please input your choice:")

    return option

# Process: display_instructions() is defined as a function in the program and give instruction on how
# play WordGuesser.
def display_instructions():

    # Output: The program will tell how many incorrect letter the user can get, and what is the 
    # objective of the game.
    print("----------------------------Instructions----------------------------")
    print("        Try and guess all of the letters in a secret word.          ")
    print("If you guess correctly than letters are revealed in the secret word.")
    print("     You can only guess an incorrect letter five times.             ")
    print("                If you guess the word you win                       ")
    print("                             Good Luck                              ")

    return get_option()

def get_word(ml):

    # Process: With the help of the random module the progam will pick randomly from the master list
    # and implement function with the random word.
    return list(random.choice(ml))

def play_game():

    # Process: Word the variable will contain the random word, and asterisks_list will turn the
    # letter of the word into asterisks. Than the program will assign the two variable 
    # negative point that has value of 0, and max negative point which has value of 5. Finally
    # the guessed letter using the function set convert the string to a set of characters.
    word = get_word(master_list)
    asterisks_list = ["*"]*len(word)
    negative_point = 0
    max_negative_point = 5
    guessed_letters = set()

    # Output: The program will tell how many letter is in the word.
    print("Your word has", len(word),"letters!")

    # Process The program will implement a while loop that only be stopped if the negative points is
    # greater than the max negative point, or if there is  no asterisks in the asterisk_list.
    while negative_point < max_negative_point and "*" in asterisks_list:

        # Output: The program will tell the user to input a letter in the asterisks_list.
        print("Guess a letter: ", " ".join(asterisks_list),":")
        
        # Process: The program will conver the user input into lowercass letter.
        letter = input().lower()

        # Process: The program will check if the given input is already guess.
        if letter in guessed_letters:

            # Output: If the the user did inputted the same letter again than the program will tell
            # them that they already guess that letter.
            print("The letter is already guess choose another one")

        # Process: The program will check if the letter given by user is the same letter in the word.
        elif letter in word:

            # Process: The progam will check the character in the word letters.
            for i, char in enumerate(word):

                # Process: If the program will check if the character in the word is same as the letter
                # provided by the user
                if char == letter:

                    # Process: If the user letter is the same as the character than the program will
                    # find the  orginal spot of the letter in the word
                    asterisks_list[i] = letter
            #Process: Finally the program will replace the asterisks with that letter.
            guessed_letters.add(letter)

        # Process: If the user inputted a letter which is not repeated and it not in the word than
        # the user will recieve a negative point.
        else:
            negative_point += 1
            guessed_letters.add(letter)
            # Output: The program will warn the user that it was wrong letter.
            print("Wrong", letter," is not in the word")

    # Process: If the user got all the letter rights, and got rid of all the asterisks in the game 
    # than the user wins the game.
    if "*" not in asterisks_list:

        # Output: The program will congrat the user on guess all the letters in the word, and confirm
        # by printing the answer itself.
        print("Congrats!, You guess the word",word)
        
    # Process: If the program  negative point has pass the max negative point than the program  will
    # than program will confirm to the user that it is game over.
    else:

        # Output: The program will print game over, and show what is the answer.
        print("Game Over!,the word was",word)
        return play_game()
    
# Process: main() is defined as a function in the program and\ based on user input on option
# can activate play_game() , or display_instruction()
def main():

    # Process: The function has a while loop in which the user can input another value again.
    while True:
        
        # Process: The function get_option is turn into a variable called option.
        option = get_option()

        # Process: If the option input recieve 0 than the program will activate play_game().
        if option == '0':
            play_game()

        # Process: If the option input recieve 1 than the program will activate play_game().
        elif option == '1':
            display_instructions()
        
        #Process: If the option input recieve 2 than the main function will be return
        elif option == '2':
            return

        # Process: The program will check if the user has inputted anything beside 0,1 and 2.
        else:
            # Output: If the option input has  recieve anything else than 0 and one 
            # the program will tell the user that is invalid option
            print("Invalid option. Please try again.")
main()