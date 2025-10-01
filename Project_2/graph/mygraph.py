import pandas as pd
import matplotlib.pyplot as plt

# Load the CSV data into a DataFrame
data = pd.read_csv('simulation_results.csv')

# Extract columns for plotting
probabilities = data['Probability']
living_cells = data['Living Cells']

# Create the plot
plt.figure(figsize=(10, 6))
plt.plot(probabilities, living_cells, marker='o', linestyle='-', color='b')
plt.title('Effect of Initial Probability on Living Cells')
plt.xlabel('Initial Probability')
plt.ylabel('Number of Living Cells')
plt.xticks([i / 10 for i in range(11)])  # Set x-ticks from 0.0 to 1.0
plt.grid(True)

# Show the plot
plt.tight_layout()
plt.show()

# Optionally, save the plot to a file
plt.savefig('simulation_graph.png')
