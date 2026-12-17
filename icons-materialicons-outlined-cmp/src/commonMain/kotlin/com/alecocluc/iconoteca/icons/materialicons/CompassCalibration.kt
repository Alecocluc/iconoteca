package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.CompassCalibration: ImageVector
    get() {
        if (_CompassCalibration != null) {
            return _CompassCalibration!!
        }
        _CompassCalibration = ImageVector.Builder(
            name = "CompassCalibration",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 12f)
                curveToRelative(-2.76f, 0f, -5f, 2.24f, -5f, 5f)
                reflectiveCurveToRelative(2.24f, 5f, 5f, 5f)
                reflectiveCurveToRelative(5f, -2.24f, 5f, -5f)
                reflectiveCurveToRelative(-2.24f, -5f, -5f, -5f)
                close()
                moveToRelative(0f, 8f)
                curveToRelative(-1.65f, 0f, -3f, -1.35f, -3f, -3f)
                reflectiveCurveToRelative(1.35f, -3f, 3f, -3f)
                reflectiveCurveToRelative(3f, 1.35f, 3f, 3f)
                reflectiveCurveToRelative(-1.35f, 3f, -3f, 3f)
                close()
                moveToRelative(0f, -17f)
                curveTo(8.1f, 3f, 4.56f, 4.59f, 2f, 7.15f)
                lineToRelative(5f, 5f)
                arcToRelative(7.06f, 7.06f, 0f, false, true, 10f, -0.01f)
                lineToRelative(5f, -5f)
                curveTo(19.44f, 4.59f, 15.9f, 3f, 12f, 3f)
                close()
                moveToRelative(4.84f, 6.47f)
                curveToRelative(-1.44f, -0.91f, -3.1f, -1.4f, -4.84f, -1.4f)
                curveToRelative(-1.74f, 0f, -3.41f, 0.49f, -4.85f, 1.41f)
                lineTo(4.94f, 7.26f)
                curveTo(6.99f, 5.79f, 9.44f, 5f, 12f, 5f)
                curveToRelative(2.56f, 0f, 5f, 0.79f, 7.05f, 2.26f)
                lineToRelative(-2.21f, 2.21f)
                close()
            }
        }.build()
        return _CompassCalibration!!
    }

@Suppress("ObjectPropertyName")
private var _CompassCalibration: ImageVector? = null
