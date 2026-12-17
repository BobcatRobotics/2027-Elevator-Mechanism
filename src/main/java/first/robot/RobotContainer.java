// Copyright (c) 2021-2026 Littleton Robotics
// http://github.com/Mechanical-Advantage
//
// Use of this source code is governed by a BSD license
// that can be found in the AdvantageKit-License.md file
// at the root directory of this project.

package first.robot;

import first.robot.constants.RobotConstants;
import first.robot.util.OpModeChooser;
import org.wpilib.hardware.hal.RobotMode;
import org.wpilib.math.geometry.Pose2d;
import org.wpilib.math.geometry.Rotation2d;

import org.wpilib.command3.Command;
import org.wpilib.command3.Trigger;
import org.wpilib.command3.button.CommandGamepad;
import org.wpilib.command3.sysid.SysIdRoutine;

/**
 * This class is where the bulk of the robot should be declared. Since
 * Command-based is a
 * "declarative" paradigm, very little robot logic should actually be handled in
 * the {@link Robot}
 * periodic methods (other than the scheduler calls). Instead, the structure of
 * the robot (including
 * subsystems, commands, and button mappings) should be declared here.
 */
public class RobotContainer {
    // Subsystems

    // Controller
    private final CommandGamepad controller = new CommandGamepad(0);

    // Autonomous chooser
    private final OpModeChooser<Command> autoChooser;

    /**
     * The container for the robot. Contains subsystems, OI devices, and commands.
     */
    public RobotContainer() {
        switch (RobotConstants.currentMode) {
            case REAL:
                break;

            case SIM:
                // Sim robot, instantiate physics sim IO implementations
                break;

            default:
                // Replayed robot, disable IO implementations
                break;
        }

        // Set up auto routines
        // COMMANDS_V3_START
        // // TODO: Enable PathPlanner AutoBuilder once PathPlannerLib supports Commands
        // v3
        autoChooser = new OpModeChooser<>(RobotMode.AUTONOMOUS);
        autoChooser.addDefault("None", Command.noRequirements(coroutine -> {
        }).named("None"));
        // COMMANDS_END

        // Set up SysId routines

        // Configure the button bindings
        configureButtonBindings();
    }

    /**
     * Use this method to define your trigger->command mappings. Triggers can be
     * created via the
     * {@link Trigger#Trigger(java.util.function.BooleanSupplier)} constructor with
     * an arbitrary
     * predicate, or via the named factories in CommandGenericHID's subclasses for
     * {@link
     * CommandGamepad Gamepad} gamepads or flight joysticks.
     */
    private void configureButtonBindings() {
        // Disable Gamepad's built-in per-axis deadbands (0.1 by default) so
        // DriveCommands
        // can apply a radial deadband to the left stick without double-deadbanding or
        // snapping near-cardinal inputs to the axes.
        controller.getGamepad().setLeftXDeadband(0.0);
        controller.getGamepad().setLeftYDeadband(0.0);
        controller.getGamepad().setRightXDeadband(0.0);
        controller.getGamepad().setRightYDeadband(0.0);

    }

    /**
     * Use this to pass the autonomous command to the main {@link Robot} class.
     *
     * @return the command to run in autonomous
     */
    public Command getAutonomousCommand() {
        return autoChooser.get();
    }
}