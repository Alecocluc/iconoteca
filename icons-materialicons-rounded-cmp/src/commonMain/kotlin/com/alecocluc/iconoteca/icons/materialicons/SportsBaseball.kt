package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.SportsBaseball: ImageVector
    get() {
        if (_SportsBaseball != null) {
            return _SportsBaseball!!
        }
        _SportsBaseball = ImageVector.Builder(
            name = "SportsBaseball",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.81f, 6.28f)
                curveTo(2.67f, 7.9f, 2f, 9.87f, 2f, 12f)
                reflectiveCurveToRelative(0.67f, 4.1f, 1.81f, 5.72f)
                curveTo(6.23f, 16.95f, 8f, 14.68f, 8f, 12f)
                reflectiveCurveTo(6.23f, 7.05f, 3.81f, 6.28f)
                close()
                moveToRelative(16.38f, 0f)
                curveTo(17.77f, 7.05f, 16f, 9.32f, 16f, 12f)
                reflectiveCurveToRelative(1.77f, 4.95f, 4.19f, 5.72f)
                curveTo(21.33f, 16.1f, 22f, 14.13f, 22f, 12f)
                reflectiveCurveToRelative(-0.67f, -4.1f, -1.81f, -5.72f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 12f)
                curveToRelative(0f, -3.28f, 1.97f, -6.09f, 4.79f, -7.33f)
                curveTo(17.01f, 3.02f, 14.63f, 2f, 12f, 2f)
                reflectiveCurveTo(6.99f, 3.02f, 5.21f, 4.67f)
                curveTo(8.03f, 5.91f, 10f, 8.72f, 10f, 12f)
                reflectiveCurveToRelative(-1.97f, 6.09f, -4.79f, 7.33f)
                curveTo(6.99f, 20.98f, 9.37f, 22f, 12f, 22f)
                reflectiveCurveToRelative(5.01f, -1.02f, 6.79f, -2.67f)
                arcTo(8.002f, 8.002f, 0f, false, true, 14f, 12f)
                close()
            }
        }.build()
        return _SportsBaseball!!
    }

@Suppress("ObjectPropertyName")
private var _SportsBaseball: ImageVector? = null
