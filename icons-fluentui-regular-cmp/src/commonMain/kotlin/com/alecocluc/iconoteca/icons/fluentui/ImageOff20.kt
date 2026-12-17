package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ImageOff20: ImageVector
    get() {
        if (_ImageOff20 != null) {
            return _ImageOff20!!
        }
        _ImageOff20 = ImageVector.Builder(
            name = "ImageOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(1.4f, 1.41f)
                arcTo(2.99f, 2.99f, 0f, false, false, 3f, 6f)
                verticalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, 3f)
                horizontalLineToRelative(8f)
                curveToRelative(0.65f, 0f, 1.25f, -0.2f, 1.74f, -0.55f)
                lineToRelative(1.4f, 1.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.71f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveToRelative(6.56f, 7.97f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.46f, 0.31f)
                lineToRelative(-4.67f, 4.59f)
                arcTo(2f, 2f, 0f, false, true, 4f, 14f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, true, 0.28f, -1.02f)
                lineToRelative(5.13f, 5.14f)
                close()
                moveTo(6f, 16f)
                arcToRelative(2f, 2f, 0f, false, true, -1.01f, -0.27f)
                lineToRelative(4.66f, -4.58f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(4.66f, 4.58f)
                arcTo(2f, 2f, 0f, false, true, 14f, 16f)
                horizontalLineTo(6f)
                close()
                moveTo(16f, 6f)
                verticalLineToRelative(7.88f)
                lineToRelative(0.9f, 0.9f)
                arcTo(3f, 3f, 0f, false, false, 17f, 14f)
                verticalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, -3f)
                horizontalLineTo(6f)
                arcToRelative(3f, 3f, 0f, false, false, -0.78f, 0.1f)
                lineToRelative(0.9f, 0.9f)
                horizontalLineTo(14f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveToRelative(-2f, 1.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                close()
                moveToRelative(-1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
            }
        }.build()
        return _ImageOff20!!
    }

@Suppress("ObjectPropertyName")
private var _ImageOff20: ImageVector? = null
