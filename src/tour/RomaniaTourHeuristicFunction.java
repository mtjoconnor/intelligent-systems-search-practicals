package tour;

import java.util.LinkedHashSet;
import java.util.Set;

import search.Node;
import search.NodeFunction;

public class RomaniaTourHeuristicFunction implements NodeFunction {
	protected final Set<City> citiesToVisit;
	protected final City goalCity;

	public RomaniaTourHeuristicFunction(Set<City> citiesToVisit, City goalCity) {
		this.citiesToVisit = new LinkedHashSet<City>(citiesToVisit);
		this.goalCity = goalCity;
	}

	public int evaluate(Node node) {
		TourState tourState = (TourState)node.state;
		Set<City> remainingCities = new LinkedHashSet<City>(citiesToVisit);
		remainingCities.removeAll(tourState.visitedCities);
		remainingCities.remove(tourState.currentCity);

		if (remainingCities.isEmpty())
			return tourState.currentCity.getShortestDistanceTo(goalCity);

		int minimumRequiredDistance = 0;
		for (City city : remainingCities) {
			int currentToCityDistance = tourState.currentCity.getShortestDistanceTo(city);
			int cityToGoalDistance = city.getShortestDistanceTo(goalCity);
			if (currentToCityDistance == Integer.MAX_VALUE || cityToGoalDistance == Integer.MAX_VALUE)
				return Integer.MAX_VALUE;
			minimumRequiredDistance = Math.max(minimumRequiredDistance, currentToCityDistance + cityToGoalDistance);
		}
		return minimumRequiredDistance;
	}
}
