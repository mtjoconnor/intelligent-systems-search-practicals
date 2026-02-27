package tour;

import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Objects;
import java.util.Set;

import search.Action;
import search.State;

public class TourState implements State {
	protected final Set<City> visitedCities;
	protected final City currentCity;
	
	public TourState(City startCity) {
		this.visitedCities = Collections.emptySet();
		this.currentCity = startCity;
	}
	public TourState(Set<City> visitedCities, City currentCity) {
		this.visitedCities = visitedCities;
		this.currentCity = currentCity;
	}
	@Override
	public Set<Road> getApplicableActions() {
		return currentCity.outgoingRoads;
	}
	@Override
	public State getActionResult(Action action) {
		Road road = (Road)action;
		Set<City> newVisitedCities = new LinkedHashSet<City>(visitedCities);
		newVisitedCities.add(road.targetCity);
		return new TourState(newVisitedCities, road.targetCity);
	}
	@Override
	public boolean equals(Object that) {
		if (this == that)
			return true;
		if (!(that instanceof TourState))
			return false;
		TourState thatTourState = (TourState)that;
		return visitedCities.equals(thatTourState.visitedCities)
			&& currentCity.equals(thatTourState.currentCity);
	}
	@Override
	public int hashCode() {
		return Objects.hash(visitedCities, currentCity);
	}
}
