package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.GolfCourse: ImageVector
    get() {
        if (_GolfCourse != null) {
            return _GolfCourse!!
        }
        _GolfCourse = ImageVector.Builder(
            name = "GolfCourse",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 19.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 18.03f)
                verticalLineTo(8.98f)
                lineToRelative(4.22f, -2.15f)
                curveToRelative(0.73f, -0.37f, 0.73f, -1.43f, -0.01f, -1.79f)
                lineToRelative(-4.76f, -2.33f)
                curveTo(9.78f, 2.38f, 9f, 2.86f, 9f, 3.6f)
                verticalLineTo(19f)
                curveToRelative(0f, 0.55f, -0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                verticalLineToRelative(-0.73f)
                curveToRelative(-1.79f, 0.35f, -3f, 0.99f, -3f, 1.73f)
                curveToRelative(0f, 1.1f, 2.69f, 2f, 6f, 2f)
                reflectiveCurveToRelative(6f, -0.9f, 6f, -2f)
                curveToRelative(0f, -0.99f, -2.16f, -1.81f, -5f, -1.97f)
                close()
            }
        }.build()
        return _GolfCourse!!
    }

@Suppress("ObjectPropertyName")
private var _GolfCourse: ImageVector? = null
