package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.HeatPump: ImageVector
    get() {
        if (_HeatPump != null) {
            return _HeatPump!!
        }
        _HeatPump = ImageVector.Builder(
            name = "HeatPump",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 3f)
                horizontalLineTo(5f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(14f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveToRelative(-6.25f, 4.08f)
                curveToRelative(0.82f, 0.12f, 1.57f, 0.44f, 2.2f, 0.91f)
                lineToRelative(-2.2f, 2.2f)
                verticalLineTo(7.08f)
                close()
                moveToRelative(-1.5f, 0f)
                verticalLineToRelative(3.11f)
                lineToRelative(-2.2f, -2.2f)
                curveToRelative(0.63f, -0.47f, 1.38f, -0.79f, 2.2f, -0.91f)
                close()
                moveTo(7.99f, 9.05f)
                lineToRelative(2.2f, 2.2f)
                horizontalLineTo(7.08f)
                curveToRelative(0.12f, -0.82f, 0.44f, -1.57f, 0.91f, -2.2f)
                close()
                moveToRelative(-0.91f, 3.7f)
                horizontalLineToRelative(3.11f)
                lineToRelative(-2.2f, 2.2f)
                curveToRelative(-0.47f, -0.63f, -0.79f, -1.38f, -0.91f, -2.2f)
                close()
                moveToRelative(4.17f, 4.17f)
                curveToRelative(-0.82f, -0.12f, -1.57f, -0.44f, -2.2f, -0.91f)
                lineToRelative(2.2f, -2.2f)
                verticalLineToRelative(3.11f)
                close()
                moveTo(12f, 13f)
                curveToRelative(-0.55f, 0f, -1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                close()
                moveToRelative(0.75f, 3.92f)
                verticalLineToRelative(-3.11f)
                lineToRelative(2.2f, 2.2f)
                curveToRelative(-0.63f, 0.47f, -1.38f, 0.79f, -2.2f, 0.91f)
                close()
                moveToRelative(3.26f, -1.97f)
                lineToRelative(-2.2f, -2.2f)
                horizontalLineToRelative(3.11f)
                curveToRelative(-0.12f, 0.82f, -0.44f, 1.57f, -0.91f, 2.2f)
                close()
                moveToRelative(-2.2f, -3.7f)
                lineToRelative(2.2f, -2.2f)
                curveToRelative(0.47f, 0.64f, 0.79f, 1.39f, 0.91f, 2.2f)
                horizontalLineToRelative(-3.11f)
                close()
            }
        }.build()
        return _HeatPump!!
    }

@Suppress("ObjectPropertyName")
private var _HeatPump: ImageVector? = null
