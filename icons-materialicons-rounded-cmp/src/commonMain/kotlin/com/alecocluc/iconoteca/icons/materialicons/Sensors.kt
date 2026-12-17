package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Sensors: ImageVector
    get() {
        if (_Sensors != null) {
            return _Sensors!!
        }
        _Sensors = ImageVector.Builder(
            name = "Sensors",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.54f, 8.54f)
                curveToRelative(0.35f, 0.35f, 0.37f, 0.88f, 0.1f, 1.29f)
                arcToRelative(4.006f, 4.006f, 0f, false, false, 0f, 4.34f)
                curveToRelative(0.27f, 0.41f, 0.24f, 0.95f, -0.11f, 1.29f)
                curveToRelative(-0.43f, 0.43f, -1.17f, 0.4f, -1.51f, -0.11f)
                arcTo(5.995f, 5.995f, 0f, false, true, 6f, 12f)
                curveToRelative(0f, -1.21f, 0.36f, -2.33f, 0.97f, -3.28f)
                curveToRelative(0.36f, -0.54f, 1.11f, -0.64f, 1.57f, -0.18f)
                close()
                moveToRelative(6.92f, 6.92f)
                curveToRelative(0.43f, 0.43f, 1.17f, 0.4f, 1.51f, -0.11f)
                arcToRelative(5.982f, 5.982f, 0f, false, false, 0f, -6.71f)
                curveToRelative(-0.34f, -0.5f, -1.08f, -0.54f, -1.51f, -0.11f)
                curveToRelative(-0.35f, 0.35f, -0.37f, 0.88f, -0.11f, 1.29f)
                arcToRelative(3.99f, 3.99f, 0f, false, true, 0.01f, 4.35f)
                curveToRelative(-0.27f, 0.41f, -0.24f, 0.95f, 0.1f, 1.29f)
                close()
                moveTo(12f, 10f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                reflectiveCurveToRelative(2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(6.32f, 8.32f)
                curveToRelative(0.42f, 0.42f, 1.12f, 0.39f, 1.5f, -0.08f)
                curveTo(21.18f, 16.53f, 22f, 14.36f, 22f, 12f)
                reflectiveCurveToRelative(-0.82f, -4.53f, -2.18f, -6.24f)
                curveToRelative(-0.37f, -0.47f, -1.07f, -0.5f, -1.5f, -0.08f)
                curveToRelative(-0.36f, 0.36f, -0.4f, 0.92f, -0.08f, 1.32f)
                curveToRelative(1.1f, 1.37f, 1.76f, 3.11f, 1.76f, 5f)
                reflectiveCurveToRelative(-0.66f, 3.63f, -1.76f, 5f)
                curveToRelative(-0.32f, 0.39f, -0.28f, 0.96f, 0.08f, 1.32f)
                close()
                moveTo(5.68f, 5.68f)
                curveToRelative(-0.42f, -0.42f, -1.12f, -0.39f, -1.5f, 0.08f)
                curveTo(2.82f, 7.47f, 2f, 9.64f, 2f, 12f)
                reflectiveCurveToRelative(0.82f, 4.53f, 2.18f, 6.24f)
                curveToRelative(0.37f, 0.47f, 1.07f, 0.5f, 1.5f, 0.08f)
                curveToRelative(0.36f, -0.36f, 0.4f, -0.92f, 0.08f, -1.32f)
                curveTo(4.66f, 15.63f, 4f, 13.89f, 4f, 12f)
                reflectiveCurveToRelative(0.66f, -3.63f, 1.76f, -5f)
                curveToRelative(0.32f, -0.39f, 0.28f, -0.96f, -0.08f, -1.32f)
                close()
            }
        }.build()
        return _Sensors!!
    }

@Suppress("ObjectPropertyName")
private var _Sensors: ImageVector? = null
