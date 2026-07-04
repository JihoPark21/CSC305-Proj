# Visualizer for Github Java Projects/Files

Final project for CSC 305

A Java Maven project utilizing swing, plantUml, TULIP, and javaparser to create a GUI that takes a Github url 
to a repository or a file and displays information.

### Issues

- The metrics panel does not work properly.
- Slow, even with the java parser running in a separate thread. Most likely due to parser being very unoptimized.

### Lessons learned

One of the main lessons we learned during the course was MVC and clean coding. This project was built over 
the course following the DRY, KIS, and SRP fundamentals. Other important takeaways include building tools 
and how to use them (Maven), documentation (Javadoc), and the use of loggers.

