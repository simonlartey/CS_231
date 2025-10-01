import pandas as pd
import matplotlib.pyplot as plt

# Load the data from the CSV file
data = pd.read_csv("shortest_queue_results.csv")

# Plot the graph
plt.figure(figsize=(10, 6))  # Set the figure size
plt.plot(
    data["Number of Servers"], 
    data["Average Wait Time"], 
    marker='o', linestyle='-', color='b', markersize=8, label='Avg. Wait Time'
)

# Add title and labels
plt.title("ShortestQueue Dispatcher: Average Wait Time vs. Number of Servers", fontsize=16)
plt.xlabel("Number of Servers", fontsize=14)
plt.ylabel("Average Wait Time", fontsize=14)

# Add grid and legend
plt.grid(True)
plt.legend()

# Display the graph
plt.show()
