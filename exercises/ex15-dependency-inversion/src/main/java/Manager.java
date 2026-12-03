/**
 * Exercise (Chapter 9: Design Principles) — the Dependency Inversion Principle.
 *
 * <p>{@code Manager} is the <em>high-level</em> class: managing work is the core
 * logic we care about. {@link Worker} and {@link SuperWorker} are <em>low-level</em>
 * details. {@code Manager} depends only on the {@link IWorker} abstraction, never
 * on a concrete worker class, so it works with <em>any</em> implementation of
 * {@code IWorker}, including ones that do not exist yet. Adding another kind of
 * worker does not require changing this class.
 *
 * <p>Relevant reading: 9.2.5. DIP (see the "Example: managers and workers"
 * section, which this exercise is based on).
 */
public class Manager {

  private IWorker worker;

  /**
   * Sets the worker that this manager manages.
   *
   * @param worker the worker to manage
   */
  public void setWorker(IWorker worker) {
    this.worker = worker;
  }

  /**
   * Manages the current worker by telling them to do their work.
   *
   * @return a description of the work that was done
   */
  public String manage() {
    return worker.work();
  }
}
