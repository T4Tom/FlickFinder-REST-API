# COM1008 - Software Engineering

# Assignment 1 - Report

**Student Name: Tom Sharpe**

**Student ID: 6857737**

## 1.1 Proto Personas

### Persona 1

**Stephanie, a General Surgeon**

Stephanie, age 45, is working as a general surgeon at St Thomas' Hospital in London. On top of her strenuous working hours at the hospital, Stephanie has many responsibilities, including looking after her mother who suffers from parkinson's disease and caring for her two children. She therefore doesn't have very much free time to enjoy her hobbies, as most of her time at home is spent either writing up reports for work or helping her children with their school work. Stephanie got her medical degree from Imperial College London in 2004, and was part of the first cohort of ICSM (Imperial College School of Medicine) doctors.

Stephanie enjoys watching rom-com movies when she has the time, but finds the process of finding new highly-rated movies to watch very time consuming, so often chooses instead to watch the first results that show up under the genre. This method has meant that a lot of the movies she has watched recently have been lackluster and she's been less excited to watch each subsequent movie. Recently, however, Stephanie became interested in the Flickfinder system, as she thinks it might be a much faster and easier way to find high quality movies so that she can spend less time trying to find the movies and more time enjoying them.

### Persona 2

**Joseph, a University Student**

Joseph, age 19, is a second year Physics student at the University of Surrey in Guildford. Before joining the university he attended John Hampden Grammar School in High Wycombe, where he was a member of the Audio Visual team, and partook in the production of several filmed shows and events. This experience led him to gain a fascination for filmmaking and visual effects. Because of this, he joined the Film society last year at his university, where he befriended fellow film enthusiasts. The group now attend the society less frequently, but still host a movie night bi-weekly amongst themselves so that they can catch up with each other.

Despite being unemployed currently, Joseph is passionate about becoming an astrophysicist once he graduates. Because of this, his interest in science fiction films has skyrocketed recently, and he wants to start watching more science fiction films at movie night with his friends. After having done some research, Joseph has found the Flickfinder platform and thinks it would be a great way to find science fiction movies that some of his friends' favourite actors act in, so that they enjoy the movie too.

## 1.2 Scenario

**Searching for Films on Movie Night**

Joseph is a Physics student at the University of Surrey who attends a bi-weekly movie night with his friends. He has decided that he would like to watch more science fiction movies with his friends at movie night, but he wants to make sure that the movies they watch also have some of his friends' favourite actors in them so that they are more likely to enjoy watching. Currently, the group has  been watching whatever has been on at the film society at the university, but since Joseph is wanting to specialise the films to watch more science fiction movies that won't work going forward. He has instead identified Flickfinder as a new potential method to find films that everyone will enjoy watching.

Joseph uses the Flickfinder service to search for all the movies that his friend's favourite actor, Harrison Ford, has been in. From there, Joseph is able to identify science fiction movies that he would want to watch, such as Star Wars and Ender's Game. In this way, Joseph and his friends are able to identify movies which are highly rated, and they are most likely to enjoy.

## 1.3 User Stories

### User Story 1

**Search Movies by Actor**

As a casting director, I want to be able to search for movies a certain actor has played in so that I can get a better idea of their past work and see if they would be a good fit for the next movie that I'm casting.

### User Story 2

**Sort Movies by Rating**

As someone who hasn't watched very many movies, I want to be able to get a list of the best movies of all time so that I can catch up on watching the popular movies that I've missed out on.

### User Story 3

**Get Actors in Movie**

As someone who enjoys identifying actors in movies, I need to be able to get a cast list for the movie I'm watching so that I can identify who is playing each character.

### User Story 4

**Get Highest Rated Movies from Previous Years**

As a media journalist, I need to be able to get the highest rated movies from any given year so that I can keep track of trends in movie popularity to write about in my article.

### User Story 5

**Keep Track of Movies to Watch**

As a frequent user, I want to be able to use the platform to keep track of which movies I've watched, and which ones I am still yet to watch, so that I know what I'm doing when it comes around to watching the movie.

### User Story 6

**Add Ratings to Watched Movies**

As a logged in user, I want to be able to leave reviews for the movies I've watched so that other users have a more informed experience on the paltform when deciding which movie to watch.

## 2 Critical Analysis and Reflection

### 2.1 Reflection

Overall, the project progressed very easily, with only minor hitches. I was able to implement all "must have", "should have" and "could have" requirements along with their respective JUnit tests. I managed to successfully implement the "limit" and "votes" query functionality, and created all of the REST API routes that I was supplied with. I ran into a bit of an issue when testing the movie ratings per year, since the database was last updated in 2022 and I only thought to test it using the year 2024 originally. I eventually realized what was wrong and managed to fix the issue, however. 
In order to improve the project, the "limit" and "votes" queries could be combined so that the user can, for example, search for the best movies in 1999 with over 10000 votes and limit the response to only 10 movies. This would mean the application would be more future-proofed, so that more complex features could be added in the future.

### 2.2 Professional Aspects

On top of the technical implementation of the requirements, this project needs to incorporate several key professional aspects of software development so that it is still relevant in the future. 
One way this can be achieved is by ensuring that written code is maintainable, so that future developers can understand and update it as needed. In this project, we ensure that our code is modular and can be applied to different scenarios. This makes it easier to determine where logic will be found in the file system, and means that the system is flexible to future changes.
Flickfinder also uses the MVC (Model View Controller) pattern as its architecture, which ensures that it efficiently accesses the database with only one Data Access Object (DAO) at a time. 
Legal issues also needed to be considered when developing the Flickfinder application, such as following the General Data Protection Regulation (GDPR) when accessing people's personal data. For example, Flickfinder needs to lawfully collect and store data on its users, who have the right to view or delete their data at any point.
In order to meet ethical requirements, Flickfinder might choose to add accessibility settings to its application, so that users with disabilities are still able to benefit from the software. Examples of accessibility settings might include screen reader compatibility or high-contrast modes.
It is also important that Flickfinder is sustainable so that it will be a viable option for consumers into the future. The amount of energy that the servers are using should be consdered, as well as where that energy is being supplied from, to attempt to make them as environmentally friendly as possible by minimising carbon dioxide emissions. Software should also be written as efficiently as possible, so that the used hardware draws less power.

## 3. References

Appleton, J. (2025) ‘Systems Modelling’, COM1028 Software Engineering. Lecture 3, Guildford: AP3, 21 February. 
Wikipedia Contributors (2025) Harrison Ford filmography, Wikipedia. Available at: https://en.wikipedia.org/wiki/Harrison_Ford_filmography (Accessed: 07 May 2025). 
Wikipedia Contributors (2025) Imperial College School of Medicine, Wikipedia. Available at: https://en.wikipedia.org/wiki/Imperial_College_School_of_Medicine (Accessed: 07 May 2025).
Appleton, J. (2025) ‘Software’s Role in Sustainability’, Software Engineering. Lecture 10, Guildford: AP3, 7 April. 