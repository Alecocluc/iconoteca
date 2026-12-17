package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.Cyclone: ImageVector
    get() {
        if (_Cyclone != null) {
            return _Cyclone!!
        }
        _Cyclone = ImageVector.Builder(
            name = "Cyclone",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 8f)
                curveToRelative(-2.21f, 0f, -4f, 1.79f, -4f, 4f)
                reflectiveCurveToRelative(1.79f, 4f, 4f, 4f)
                reflectiveCurveToRelative(4f, -1.79f, 4f, -4f)
                reflectiveCurveToRelative(-1.79f, -4f, -4f, -4f)
                close()
                moveToRelative(0f, 6f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 6.11f)
                curveToRelative(0f, -0.46f, -0.3f, -0.86f, -0.74f, -0.97f)
                curveTo(19.23f, 4.6f, 16.03f, 4f, 12f, 4f)
                curveToRelative(-2.15f, 0f, -4.11f, 0.86f, -5.54f, 2.24f)
                curveToRelative(0.1f, -0.65f, 0.28f, -1.69f, 0.62f, -2.96f)
                curveToRelative(0.17f, -0.64f, -0.3f, -1.28f, -0.97f, -1.28f)
                curveToRelative(-0.45f, 0f, -0.85f, 0.3f, -0.97f, 0.74f)
                curveTo(4.6f, 4.77f, 4f, 7.97f, 4f, 12f)
                curveToRelative(0f, 2.15f, 0.86f, 4.11f, 2.24f, 5.54f)
                curveToRelative(-0.65f, -0.1f, -1.69f, -0.28f, -2.96f, -0.62f)
                curveToRelative(-0.64f, -0.17f, -1.28f, 0.3f, -1.28f, 0.97f)
                curveToRelative(0f, 0.46f, 0.3f, 0.86f, 0.74f, 0.97f)
                curveTo(4.77f, 19.4f, 7.97f, 20f, 12f, 20f)
                curveToRelative(2.15f, 0f, 4.11f, -0.86f, 5.54f, -2.24f)
                curveToRelative(-0.1f, 0.65f, -0.28f, 1.69f, -0.62f, 2.96f)
                curveToRelative(-0.17f, 0.64f, 0.3f, 1.28f, 0.97f, 1.28f)
                curveToRelative(0.46f, 0f, 0.86f, -0.3f, 0.97f, -0.74f)
                curveTo(19.4f, 19.23f, 20f, 16.03f, 20f, 12f)
                curveToRelative(0f, -2.15f, -0.86f, -4.11f, -2.24f, -5.54f)
                curveToRelative(0.65f, 0.1f, 1.69f, 0.28f, 2.96f, 0.62f)
                curveToRelative(0.64f, 0.17f, 1.28f, -0.3f, 1.28f, -0.97f)
                close()
                moveTo(12f, 18f)
                curveToRelative(-3.31f, 0f, -6f, -2.69f, -6f, -6f)
                reflectiveCurveToRelative(2.69f, -6f, 6f, -6f)
                reflectiveCurveToRelative(6f, 2.69f, 6f, 6f)
                reflectiveCurveToRelative(-2.69f, 6f, -6f, 6f)
                close()
            }
        }.build()
        return _Cyclone!!
    }

@Suppress("ObjectPropertyName")
private var _Cyclone: ImageVector? = null
