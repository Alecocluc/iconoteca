package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ColorFill32: ImageVector
    get() {
        if (_ColorFill32 != null) {
            return _ColorFill32!!
        }
        _ColorFill32 = ImageVector.Builder(
            name = "ColorFill32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 21f)
                horizontalLineTo(6.24f)
                curveTo(5.56f, 21f, 5f, 21.56f, 5f, 22.25f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(19.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineToRelative(-2.69f)
                curveToRelative(0.32f, -0.62f, 0.5f, -1.32f, 0.5f, -2.06f)
                curveToRelative(0f, -0.63f, -0.18f, -1.23f, -0.35f, -1.69f)
                arcTo(3.25f, 3.25f, 0f, false, true, 29f, 22.25f)
                verticalLineToRelative(3.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 25.75f)
                verticalLineToRelative(-3.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 3f, -3.24f)
                lineTo(8f, 21f)
                close()
                moveToRelative(15f, -5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.82f, 0.43f)
                lineToRelative(0.01f, 0.01f)
                arcToRelative(23.2f, 23.2f, 0f, false, true, 1.77f, 3.07f)
                curveToRelative(0.2f, 0.43f, 0.4f, 0.99f, 0.4f, 1.49f)
                arcToRelative(3f, 3f, 0f, true, true, -6f, 0f)
                curveToRelative(0f, -0.5f, 0.2f, -1.06f, 0.4f, -1.5f)
                curveToRelative(0.2f, -0.47f, 0.48f, -0.97f, 0.73f, -1.42f)
                arcToRelative(27.64f, 27.64f, 0f, false, true, 1.04f, -1.64f)
                lineToRelative(0.08f, -0.1f)
                arcTo(1f, 1f, 0f, false, true, 23f, 16f)
                close()
                moveToRelative(-0.13f, 3.09f)
                arcToRelative(12.9f, 12.9f, 0f, false, false, -0.83f, 1.7f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.03f, 0.16f)
                lineTo(22f, 21f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-0.05f)
                lineToRelative(-0.04f, -0.16f)
                arcToRelative(12.9f, 12.9f, 0f, false, false, -0.82f, -1.7f)
                lineToRelative(-0.14f, -0.23f)
                lineToRelative(-0.13f, 0.23f)
                close()
                moveTo(13.5f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(2.13f)
                curveToRelative(0.5f, 0.15f, 0.97f, 0.42f, 1.36f, 0.82f)
                lineToRelative(4.2f, 4.2f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, 4.59f)
                lineToRelative(-5.31f, 5.3f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -4.6f, 0f)
                lineToRelative(-4.19f, -4.2f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, -4.59f)
                lineToRelative(5.3f, -5.3f)
                curveToRelative(0.37f, -0.36f, 0.79f, -0.62f, 1.24f, -0.78f)
                verticalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(-1.93f, 16.63f)
                curveToRelative(0.49f, 0.48f, 1.28f, 0.48f, 1.77f, 0f)
                lineTo(16.96f, 16f)
                horizontalLineTo(7.94f)
                lineToRelative(3.63f, 3.63f)
                close()
                moveTo(14.5f, 10f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(8.54f)
                lineToRelative(-5.13f, 5.13f)
                curveToRelative(-0.1f, 0.1f, -0.17f, 0.21f, -0.23f, 0.33f)
                horizontalLineToRelative(11.73f)
                curveToRelative(0.24f, -0.47f, 0.16f, -1.05f, -0.23f, -1.44f)
                lineTo(14.5f, 8.42f)
                verticalLineTo(10f)
                close()
            }
        }.build()
        return _ColorFill32!!
    }

@Suppress("ObjectPropertyName")
private var _ColorFill32: ImageVector? = null
