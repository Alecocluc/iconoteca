package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ColorFill16: ImageVector
    get() {
        if (_ColorFill16 != null) {
            return _ColorFill16!!
        }
        _ColorFill16 = ImageVector.Builder(
            name = "ColorFill16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(1f)
                curveToRelative(-0.2f, 0.07f, -0.4f, 0.19f, -0.56f, 0.35f)
                lineTo(3.85f, 6.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 2.12f)
                lineToRelative(2.09f, 2.09f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.12f, 0f)
                lineToRelative(2.59f, -2.59f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.12f)
                lineTo(8.56f, 3.85f)
                arcTo(1.5f, 1.5f, 0f, false, false, 8f, 3.5f)
                verticalLineToRelative(-1f)
                close()
                moveTo(7f, 4.7f)
                verticalLineToRelative(0.8f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineToRelative(-0.8f)
                lineToRelative(1.94f, 1.95f)
                curveToRelative(0.1f, 0.1f, 0.15f, 0.23f, 0.15f, 0.36f)
                arcTo(0.5f, 0.5f, 0f, false, false, 10f, 7f)
                horizontalLineTo(4.7f)
                lineTo(7f, 4.7f)
                close()
                moveTo(4.7f, 8f)
                horizontalLineToRelative(4.6f)
                lineTo(7.34f, 9.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0f)
                lineTo(4.7f, 8f)
                close()
                moveToRelative(7.92f, 4.78f)
                arcTo(1f, 1f, 0f, false, true, 12f, 13f)
                horizontalLineTo(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, false, true, 0.89f, -1f)
                lineToRelative(-0.74f, -0.73f)
                arcToRelative(2.56f, 2.56f, 0f, false, true, -0.05f, -0.05f)
                arcTo(2f, 2f, 0f, false, false, 2f, 11f)
                verticalLineToRelative(1f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(2f, 2f, 0f, false, false, 1.98f, -1.7f)
                curveToRelative(-0.39f, 0.28f, -0.85f, 0.46f, -1.36f, 0.48f)
                close()
                moveTo(12.5f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.39f, 0.19f)
                lineToRelative(-0.01f, 0.01f)
                lineToRelative(-0.04f, 0.05f)
                arcToRelative(10.07f, 10.07f, 0f, false, false, -0.85f, 1.3f)
                curveToRelative(-0.1f, 0.2f, -0.21f, 0.48f, -0.21f, 0.74f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                curveToRelative(0f, -0.26f, -0.1f, -0.53f, -0.2f, -0.73f)
                arcToRelative(5.75f, 5.75f, 0f, false, false, -0.74f, -1.16f)
                lineToRelative(-0.12f, -0.15f)
                lineToRelative(-0.04f, -0.05f)
                verticalLineTo(8.2f)
                horizontalLineToRelative(-0.01f)
                arcTo(0.5f, 0.5f, 0f, false, false, 12.5f, 8f)
                close()
                moveToRelative(0f, 1.34f)
                arcToRelative(8.17f, 8.17f, 0f, false, true, 0.4f, 0.65f)
                lineToRelative(0.08f, 0.21f)
                lineToRelative(0.02f, 0.09f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                lineToRelative(0.02f, -0.09f)
                lineToRelative(0.09f, -0.2f)
                arcToRelative(4.82f, 4.82f, 0f, false, true, 0.39f, -0.66f)
                close()
            }
        }.build()
        return _ColorFill16!!
    }

@Suppress("ObjectPropertyName")
private var _ColorFill16: ImageVector? = null
