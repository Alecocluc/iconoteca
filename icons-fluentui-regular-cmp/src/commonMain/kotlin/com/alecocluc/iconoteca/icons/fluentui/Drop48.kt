package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Drop48: ImageVector
    get() {
        if (_Drop48 != null) {
            return _Drop48!!
        }
        _Drop48 = ImageVector.Builder(
            name = "Drop48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 4f)
                curveToRelative(0.33f, 0f, 0.65f, 0.13f, 0.88f, 0.37f)
                lineToRelative(0.24f, 0.23f)
                arcToRelative(68.22f, 68.22f, 0f, false, true, 7.17f, 8.23f)
                curveToRelative(3.13f, 4.3f, 6.21f, 9.88f, 6.21f, 15.42f)
                curveToRelative(0f, 5.38f, -1.6f, 9.36f, -4.31f, 12f)
                curveTo(31.49f, 42.85f, 27.83f, 44f, 24f, 44f)
                curveToRelative(-3.83f, 0f, -7.48f, -1.14f, -10.19f, -3.76f)
                curveToRelative(-2.71f, -2.63f, -4.31f, -6.61f, -4.31f, -11.99f)
                curveToRelative(0f, -5.54f, 3.01f, -11.06f, 6.11f, -15.33f)
                curveToRelative(2.9f, -3.98f, 6f, -7.06f, 7.24f, -8.29f)
                lineToRelative(0.27f, -0.26f)
                curveToRelative(0.23f, -0.24f, 0.55f, -0.37f, 0.88f, -0.37f)
                close()
                moveToRelative(-6.36f, 10.4f)
                curveTo(14.6f, 18.55f, 12f, 23.53f, 12f, 28.24f)
                curveToRelative(0f, 4.87f, 1.44f, 8.14f, 3.55f, 10.2f)
                curveToRelative(2.13f, 2.06f, 5.1f, 3.05f, 8.45f, 3.05f)
                curveToRelative(3.35f, 0f, 6.32f, -0.99f, 8.45f, -3.05f)
                curveToRelative(2.11f, -2.06f, 3.55f, -5.33f, 3.55f, -10.2f)
                curveToRelative(0f, -4.71f, -2.67f, -9.75f, -5.73f, -13.95f)
                arcTo(64.03f, 64.03f, 0f, false, false, 24f, 7f)
                arcToRelative(63.67f, 63.67f, 0f, false, false, -6.36f, 7.38f)
                close()
            }
        }.build()
        return _Drop48!!
    }

@Suppress("ObjectPropertyName")
private var _Drop48: ImageVector? = null
