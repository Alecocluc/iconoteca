package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.AutoStories: ImageVector
    get() {
        if (_AutoStories != null) {
            return _AutoStories!!
        }
        _AutoStories = ImageVector.Builder(
            name = "AutoStories",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 4.6f)
                verticalLineToRelative(12.02f)
                curveToRelative(-1.14f, -0.41f, -2.31f, -0.62f, -3.5f, -0.62f)
                curveToRelative(-1.9f, 0f, -3.78f, 0.54f, -5.5f, 1.58f)
                verticalLineTo(5.48f)
                curveTo(10.38f, 4.55f, 8.51f, 4f, 6.5f, 4f)
                reflectiveCurveTo(2.62f, 4.55f, 1f, 5.48f)
                verticalLineTo(20f)
                curveToRelative(1.52f, -1.18f, 3.43f, -2f, 5.5f, -2f)
                reflectiveCurveToRelative(3.98f, 0.82f, 5.5f, 2f)
                curveToRelative(1.52f, -1.18f, 3.43f, -2f, 5.5f, -2f)
                reflectiveCurveToRelative(3.98f, 0.82f, 5.5f, 2f)
                verticalLineTo(5.48f)
                curveToRelative(-0.63f, -0.36f, -1.3f, -0.64f, -2f, -0.88f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(19f, 0.5f)
                lineToRelative(-5f, 5f)
                verticalLineTo(15f)
                lineToRelative(5f, -4.5f)
                close()
            }
        }.build()
        return _AutoStories!!
    }

@Suppress("ObjectPropertyName")
private var _AutoStories: ImageVector? = null
