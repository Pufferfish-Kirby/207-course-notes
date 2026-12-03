/**
 * A <em>concrete strategy</em>: driving directions.
 */
public class DrivingDirections implements DirectionGenerator {

  @Override
  public String getDirections(String destination) {
    return "Drive to " + destination;
  }
}
