package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.AutoStories: ImageVector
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
                moveToRelative(18.15f, 1.35f)
                lineToRelative(-4f, 4f)
                curveToRelative(-0.1f, 0.1f, -0.15f, 0.22f, -0.15f, 0.36f)
                verticalLineToRelative(8.17f)
                curveToRelative(0f, 0.43f, 0.51f, 0.66f, 0.83f, 0.37f)
                lineToRelative(4f, -3.6f)
                arcToRelative(0.48f, 0.48f, 0f, false, false, 0.17f, -0.37f)
                verticalLineTo(1.71f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.85f, -0.36f)
                close()
                moveToRelative(4.32f, 3.85f)
                curveToRelative(-0.47f, -0.24f, -0.96f, -0.44f, -1.47f, -0.61f)
                verticalLineToRelative(12.03f)
                curveToRelative(-1.14f, -0.41f, -2.31f, -0.62f, -3.5f, -0.62f)
                curveToRelative(-1.9f, 0f, -3.78f, 0.54f, -5.5f, 1.58f)
                verticalLineTo(5.48f)
                curveTo(10.38f, 4.55f, 8.51f, 4f, 6.5f, 4f)
                curveToRelative(-1.79f, 0f, -3.48f, 0.44f, -4.97f, 1.2f)
                curveToRelative(-0.33f, 0.16f, -0.53f, 0.51f, -0.53f, 0.88f)
                verticalLineToRelative(12.08f)
                curveToRelative(0f, 0.76f, 0.81f, 1.23f, 1.48f, 0.87f)
                curveTo(3.69f, 18.4f, 5.05f, 18f, 6.5f, 18f)
                curveToRelative(2.07f, 0f, 3.98f, 0.82f, 5.5f, 2f)
                curveToRelative(1.52f, -1.18f, 3.43f, -2f, 5.5f, -2f)
                curveToRelative(1.45f, 0f, 2.81f, 0.4f, 4.02f, 1.04f)
                curveToRelative(0.67f, 0.36f, 1.48f, -0.11f, 1.48f, -0.87f)
                verticalLineTo(6.08f)
                curveToRelative(0f, -0.37f, -0.2f, -0.72f, -0.53f, -0.88f)
                close()
            }
        }.build()
        return _AutoStories!!
    }

@Suppress("ObjectPropertyName")
private var _AutoStories: ImageVector? = null
