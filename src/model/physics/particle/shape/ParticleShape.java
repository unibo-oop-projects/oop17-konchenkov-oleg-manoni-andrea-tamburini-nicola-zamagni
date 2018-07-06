package model.physics.particle.shape;

/**
*
* Represent a particle shape.
*
* @author Nicola Zamagni
*
*/
public interface ParticleShape {
   /**
    *
    * @return drag coefficient of the particle
    */
   double getDragCoeffigent();

   /**
    *
    * @return reference area of the particle, in square metres
    */
   double getReferenceArea();

   /**
    *
    * @return volume of the particle, in cubic metre
    */
   double getVolume();

}
