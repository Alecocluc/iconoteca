package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SensorOccupied: ImageVector
    get() {
        if (_SensorOccupied != null) {
            return _SensorOccupied!!
        }
        _SensorOccupied = ImageVector.Builder(
            name = "SensorOccupied",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 11f)
                curveToRelative(1.66f, 0f, 3f, -1.34f, 3f, -3f)
                reflectiveCurveToRelative(-1.34f, -3f, -3f, -3f)
                reflectiveCurveToRelative(-3f, 1.34f, -3f, 3f)
                reflectiveCurveToRelative(1.34f, 3f, 3f, 3f)
                close()
                moveToRelative(0f, 1f)
                curveToRelative(-1.84f, 0f, -3.56f, 0.5f, -5.03f, 1.37f)
                curveToRelative(-0.61f, 0.36f, -0.97f, 1.02f, -0.97f, 1.72f)
                verticalLineTo(16f)
                curveToRelative(0f, 0.55f, 0.45f, 1f, 1f, 1f)
                horizontalLineToRelative(10f)
                curveToRelative(0.55f, 0f, 1f, -0.45f, 1f, -1f)
                verticalLineToRelative(-0.91f)
                curveToRelative(0f, -0.7f, -0.36f, -1.36f, -0.97f, -1.72f)
                arcTo(9.844f, 9.844f, 0f, false, false, 12f, 12f)
                close()
                moveToRelative(10.11f, -4.21f)
                curveToRelative(0.55f, -0.23f, 0.78f, -0.88f, 0.5f, -1.41f)
                arcToRelative(12.12f, 12.12f, 0f, false, false, -4.99f, -4.99f)
                arcToRelative(1.01f, 1.01f, 0f, false, false, -1.4f, 0.5f)
                curveToRelative(-0.19f, 0.47f, -0.01f, 1.02f, 0.43f, 1.25f)
                curveToRelative(1.79f, 0.94f, 3.26f, 2.42f, 4.21f, 4.21f)
                curveToRelative(0.23f, 0.45f, 0.78f, 0.63f, 1.25f, 0.44f)
                close()
                moveTo(7.79f, 1.89f)
                curveToRelative(-0.23f, -0.55f, -0.88f, -0.78f, -1.4f, -0.5f)
                arcTo(12.06f, 12.06f, 0f, false, false, 1.4f, 6.38f)
                curveToRelative(-0.28f, 0.52f, -0.05f, 1.18f, 0.5f, 1.41f)
                arcToRelative(0.98f, 0.98f, 0f, false, false, 1.25f, -0.43f)
                curveToRelative(0.94f, -1.79f, 2.42f, -3.26f, 4.21f, -4.21f)
                curveToRelative(0.44f, -0.24f, 0.62f, -0.79f, 0.43f, -1.26f)
                close()
                moveToRelative(-5.9f, 14.32f)
                curveToRelative(-0.55f, 0.23f, -0.78f, 0.88f, -0.5f, 1.4f)
                curveToRelative(1.13f, 2.12f, 2.87f, 3.87f, 5f, 5f)
                curveToRelative(0.52f, 0.28f, 1.17f, 0.04f, 1.4f, -0.5f)
                curveToRelative(0.19f, -0.47f, 0.01f, -1.02f, -0.43f, -1.25f)
                curveToRelative(-1.79f, -0.94f, -3.26f, -2.42f, -4.21f, -4.21f)
                arcToRelative(1f, 1f, 0f, false, false, -1.26f, -0.44f)
                close()
                moveToRelative(14.32f, 5.9f)
                curveToRelative(0.23f, 0.55f, 0.88f, 0.78f, 1.4f, 0.5f)
                curveToRelative(2.12f, -1.13f, 3.87f, -2.87f, 5f, -5f)
                curveToRelative(0.28f, -0.52f, 0.04f, -1.17f, -0.5f, -1.4f)
                curveToRelative(-0.47f, -0.19f, -1.02f, -0.01f, -1.25f, 0.43f)
                curveToRelative(-0.94f, 1.79f, -2.42f, 3.26f, -4.21f, 4.21f)
                arcToRelative(1f, 1f, 0f, false, false, -0.44f, 1.26f)
                close()
            }
        }.build()
        return _SensorOccupied!!
    }

@Suppress("ObjectPropertyName")
private var _SensorOccupied: ImageVector? = null
