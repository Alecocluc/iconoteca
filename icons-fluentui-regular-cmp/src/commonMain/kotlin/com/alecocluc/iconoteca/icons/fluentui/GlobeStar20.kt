package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.GlobeStar20: ImageVector
    get() {
        if (_GlobeStar20 != null) {
            return _GlobeStar20!!
        }
        _GlobeStar20 = ImageVector.Builder(
            name = "GlobeStar20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.25f, 18f)
                horizontalLineTo(10f)
                arcToRelative(8f, 8f, 0f, true, true, 8f, -7.75f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -1.01f, -0.66f)
                arcToRelative(6.97f, 6.97f, 0f, false, false, -0.45f, -2.09f)
                horizontalLineToRelative(-2.73f)
                curveToRelative(0.08f, 0.49f, 0.13f, 1f, 0.16f, 1.53f)
                curveToRelative(-0.34f, 0.03f, -0.67f, 0.1f, -0.99f, 0.18f)
                curveToRelative(-0.03f, -0.6f, -0.1f, -1.17f, -0.19f, -1.71f)
                horizontalLineTo(7.21f)
                arcToRelative(14.87f, 14.87f, 0f, false, false, 0f, 5f)
                horizontalLineToRelative(2.16f)
                curveToRelative(-0.12f, 0.32f, -0.22f, 0.65f, -0.28f, 1f)
                horizontalLineTo(7.42f)
                curveToRelative(0.15f, 0.59f, 0.34f, 1.13f, 0.56f, 1.6f)
                curveToRelative(0.48f, 1.02f, 1.04f, 1.6f, 1.58f, 1.81f)
                curveToRelative(0.19f, 0.4f, 0.42f, 0.76f, 0.7f, 1.09f)
                close()
                moveToRelative(1.77f, -13.1f)
                curveTo(11.41f, 3.6f, 10.66f, 3f, 10f, 3f)
                curveToRelative(-0.66f, 0f, -1.4f, 0.59f, -2.02f, 1.9f)
                curveToRelative(-0.22f, 0.47f, -0.4f, 1.01f, -0.56f, 1.6f)
                horizontalLineToRelative(5.16f)
                arcToRelative(9.25f, 9.25f, 0f, false, false, -0.56f, -1.6f)
                close()
                moveTo(6.4f, 6.5f)
                curveToRelative(0.17f, -0.74f, 0.4f, -1.42f, 0.68f, -2.01f)
                curveToRelative(0.19f, -0.4f, 0.4f, -0.78f, 0.64f, -1.1f)
                arcTo(7.02f, 7.02f, 0f, false, false, 3.94f, 6.5f)
                horizontalLineToRelative(2.45f)
                close()
                moveTo(6f, 10f)
                curveToRelative(0f, -0.87f, 0.07f, -1.71f, 0.2f, -2.5f)
                horizontalLineTo(3.45f)
                arcToRelative(6.98f, 6.98f, 0f, false, false, 0f, 5f)
                horizontalLineToRelative(2.73f)
                curveTo(6.07f, 11.71f, 6f, 10.87f, 6f, 10f)
                close()
                moveToRelative(1.07f, 5.51f)
                curveToRelative(-0.27f, -0.59f, -0.5f, -1.27f, -0.68f, -2.01f)
                horizontalLineTo(3.94f)
                arcToRelative(7.02f, 7.02f, 0f, false, false, 3.77f, 3.12f)
                curveToRelative(-0.24f, -0.33f, -0.45f, -0.7f, -0.64f, -1.1f)
                close()
                moveToRelative(9f, -9.01f)
                arcToRelative(7.02f, 7.02f, 0f, false, false, -3.78f, -3.12f)
                curveToRelative(0.24f, 0.33f, 0.45f, 0.7f, 0.64f, 1.1f)
                curveToRelative(0.27f, 0.6f, 0.5f, 1.28f, 0.68f, 2.02f)
                horizontalLineToRelative(2.45f)
                close()
                moveTo(14.5f, 19f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveToRelative(0.95f, -5.6f)
                horizontalLineTo(17f)
                curveToRelative(0.48f, 0f, 0.68f, 0.64f, 0.3f, 0.94f)
                lineToRelative(-1.26f, 0.94f)
                lineToRelative(0.48f, 1.53f)
                curveToRelative(0.15f, 0.49f, -0.38f, 0.89f, -0.77f, 0.59f)
                lineToRelative(-1.25f, -0.95f)
                lineToRelative(-1.25f, 0.95f)
                curveToRelative(-0.4f, 0.3f, -0.92f, -0.1f, -0.77f, -0.59f)
                lineToRelative(0.48f, -1.53f)
                lineToRelative(-1.25f, -0.94f)
                curveToRelative(-0.4f, -0.3f, -0.2f, -0.95f, 0.3f, -0.95f)
                horizontalLineToRelative(1.54f)
                lineToRelative(0.47f, -1.53f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.96f, 0f)
                lineToRelative(0.47f, 1.53f)
                close()
            }
        }.build()
        return _GlobeStar20!!
    }

@Suppress("ObjectPropertyName")
private var _GlobeStar20: ImageVector? = null
