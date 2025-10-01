import pandas as pd
import seaborn as sns
import matplotlib.pyplot as plt

# Load CSV data for all dispatchers
random_data = pd.read_csv("random_dispatcher_wait_times.csv")
round_data = pd.read_csv("round_dispatcher_wait_times.csv")
shortest_data = pd.read_csv("shortest_dispatcher_wait_times.csv")
least_data = pd.read_csv("least_dispatcher_wait_times.csv")

# Add a 'Dispatcher' column to each dataset to identify the source
random_data['Dispatcher'] = 'Random'
round_data['Dispatcher'] = 'Round Robin'
shortest_data['Dispatcher'] = 'Shortest Queue'
least_data['Dispatcher'] = 'Least Work'

# Combine all datasets into a single DataFrame for comparison
all_data = pd.concat([random_data, round_data, shortest_data, least_data])

# Summary Statistics: Mean, Variance, Standard Deviation
summary_stats = all_data.groupby('Dispatcher')['WaitTime'].agg(
    mean='mean', variance='var', std='std'
).reset_index()

print("\nSummary Statistics:")
print(summary_stats)

# 1. Plot Distribution of Wait Times (Histograms with KDE)
plt.figure(figsize=(12, 6))
sns.histplot(data=all_data, x='WaitTime', hue='Dispatcher', kde=True, bins=50)
plt.title('Distribution of Wait Times Across Dispatchers', fontsize=16)
plt.xlabel('Wait Time', fontsize=14)
plt.ylabel('Frequency', fontsize=14)
plt.legend(title='Dispatcher')
plt.show()

# 2. Bar Plot of Average Wait Times by Dispatcher
plt.figure(figsize=(10, 6))
sns.barplot(x='Dispatcher', y='mean', data=summary_stats)
plt.title('Average Wait Time by Dispatcher', fontsize=16)
plt.xlabel('Dispatcher', fontsize=14)
plt.ylabel('Average Wait Time', fontsize=14)
plt.show()

# 3. Box Plot of Wait Times to Identify Outliers
plt.figure(figsize=(12, 6))
sns.boxplot(data=all_data, x='Dispatcher', y='WaitTime')
plt.title('Box Plot of Wait Times by Dispatcher', fontsize=16)
plt.xlabel('Dispatcher', fontsize=14)
plt.ylabel('Wait Time', fontsize=14)
plt.show()
