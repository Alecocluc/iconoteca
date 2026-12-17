package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.AutoStories: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(3f, 6.71f)
                verticalLineToRelative(9.91f)
                curveToRelative(1.14f, -0.41f, 2.31f, -0.62f, 3.5f, -0.62f)
                reflectiveCurveToRelative(2.36f, 0.21f, 3.5f, 0.62f)
                verticalLineToRelative(-9.9f)
                curveTo(8.89f, 6.25f, 7.7f, 6f, 6.5f, 6f)
                curveToRelative(-1.22f, 0f, -2.39f, 0.24f, -3.5f, 0.71f)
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
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.47f, 5.2f)
                curveToRelative(-0.47f, -0.24f, -0.96f, -0.44f, -1.47f, -0.61f)
                verticalLineToRelative(12.03f)
                curveToRelative(-1.14f, -0.41f, -2.31f, -0.62f, -3.5f, -0.62f)
                curveToRelative(-1.9f, 0f, -3.78f, 0.54f, -5.5f, 1.58f)
                verticalLineTo(5.48f)
                curveTo(10.38f, 4.55f, 8.51f, 4f, 6.5f, 4f)
                curveToRelative(-1.79f, 0f, -3.48f, 0.44f, -4.97f, 1.2f)
                curveToRelative(-0.33f, 0.16f, -0.53f, 0.51f, -0.53f, 0.88f)
                verticalLineToRelative(12.08f)
                curveToRelative(0f, 0.58f, 0.47f, 0.99f, 1f, 0.99f)
                curveToRelative(0.16f, 0f, 0.32f, -0.04f, 0.48f, -0.12f)
                curveTo(3.69f, 18.4f, 5.05f, 18f, 6.5f, 18f)
                curveToRelative(2.07f, 0f, 3.98f, 0.82f, 5.5f, 2f)
                curveToRelative(1.52f, -1.18f, 3.43f, -2f, 5.5f, -2f)
                curveToRelative(1.45f, 0f, 2.81f, 0.4f, 4.02f, 1.04f)
                curveToRelative(0.16f, 0.08f, 0.32f, 0.12f, 0.48f, 0.12f)
                curveToRelative(0.52f, 0f, 1f, -0.41f, 1f, -0.99f)
                verticalLineTo(6.08f)
                curveToRelative(0f, -0.37f, -0.2f, -0.72f, -0.53f, -0.88f)
                close()
                moveTo(10f, 16.62f)
                curveTo(8.86f, 16.21f, 7.69f, 16f, 6.5f, 16f)
                reflectiveCurveToRelative(-2.36f, 0.21f, -3.5f, 0.62f)
                verticalLineTo(6.71f)
                curveTo(4.11f, 6.24f, 5.28f, 6f, 6.5f, 6f)
                curveToRelative(1.2f, 0f, 2.39f, 0.25f, 3.5f, 0.72f)
                verticalLineToRelative(9.9f)
                close()
            }
        }.build()
        return _AutoStories!!
    }

@Suppress("ObjectPropertyName")
private var _AutoStories: ImageVector? = null
