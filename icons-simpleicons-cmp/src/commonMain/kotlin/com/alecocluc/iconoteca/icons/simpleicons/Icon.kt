package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Icon: ImageVector
    get() {
        if (_Icon != null) {
            return _Icon!!
        }
        _Icon = ImageVector.Builder(
            name = "Icon",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.92669f, 23.93457f)
                curveToRelative(-0.93754f, -0.17758f, -1.70436f, -0.94464f, -1.88217f, -1.88241f)
                curveToRelative(-0.31993f, -1.6878f, 1.13237f, -3.1401f, 2.82018f, -2.82018f)
                curveToRelative(0.93754f, 0.17781f, 1.7046f, 0.94463f, 1.8824f, 1.88217f)
                curveToRelative(0.31993f, 1.68804f, -1.13237f, 3.14034f, -2.82041f, 2.82042f)
                close()
                moveTo(21.13507f, 4.76808f)
                curveToRelative(-0.93754f, -0.1778f, -1.7046f, -0.94463f, -1.8824f, -1.8824f)
                curveToRelative(-0.31993f, -1.68805f, 1.13284f, -3.14034f, 2.82065f, -2.82019f)
                curveToRelative(0.93777f, 0.17805f, 1.70436f, 0.94487f, 1.88217f, 1.88241f)
                curveToRelative(0.31992f, 1.6878f, -1.13261f, 3.1401f, -2.82042f, 2.82018f)
                close()
                moveToRelative(-9.11415f, 1.24226f)
                curveToRelative(1.1475f, 0f, 2.21912f, 0.32347f, 3.13017f, 0.88292f)
                lineToRelative(2.58538f, -2.58562f)
                curveToRelative(-1.59582f, -1.1877f, -3.57352f, -1.89092f, -5.71555f, -1.89092f)
                curveToRelative(-5.29278f, 0f, -9.58347f, 4.29045f, -9.58347f, 9.58323f)
                curveToRelative(0f, 2.14227f, 0.70321f, 4.11997f, 1.89116f, 5.7158f)
                lineToRelative(2.58538f, -2.5854f)
                curveToRelative(-0.55945f, -0.91105f, -0.88268f, -1.9829f, -0.88268f, -3.1304f)
                curveToRelative(0f, -3.30799f, 2.68162f, -5.98961f, 5.9896f, -5.98961f)
                close()
                moveToRelative(5.10664f, 2.85936f)
                curveToRelative(0.55969f, 0.91106f, 0.88292f, 1.98267f, 0.88292f, 3.13018f)
                curveToRelative(0f, 3.30798f, -2.68162f, 5.9896f, -5.98961f, 5.9896f)
                curveToRelative(-1.1475f, 0f, -2.21935f, -0.323f, -3.13041f, -0.88268f)
                lineTo(6.30508f, 19.6922f)
                curveToRelative(1.59582f, 1.18794f, 3.57352f, 1.89115f, 5.71579f, 1.89115f)
                curveToRelative(5.29278f, 0f, 9.58323f, -4.29045f, 9.58323f, -9.58346f)
                curveToRelative(0f, -2.14227f, -0.70345f, -4.11974f, -1.89092f, -5.7158f)
                close()
            }
        }.build()
        return _Icon!!
    }

@Suppress("ObjectPropertyName")
private var _Icon: ImageVector? = null
