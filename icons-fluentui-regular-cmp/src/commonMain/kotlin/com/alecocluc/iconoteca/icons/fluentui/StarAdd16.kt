package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StarAdd16: ImageVector
    get() {
        if (_StarAdd16 != null) {
            return _StarAdd16!!
        }
        _StarAdd16 = ImageVector.Builder(
            name = "StarAdd16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.8f, 2.1f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, -1.6f, 0f)
                lineTo(5.66f, 5.18f)
                lineToRelative(-3.4f, 0.5f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, -0.5f, 1.53f)
                lineToRelative(2.46f, 2.4f)
                lineTo(3.65f, 13f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, 1.3f, 0.95f)
                lineToRelative(0.92f, -0.48f)
                arcToRelative(5.48f, 5.48f, 0f, false, true, -0.46f, -0.89f)
                lineToRelative(-0.74f, 0.39f)
                lineToRelative(0.56f, -3.24f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, -0.26f, -0.8f)
                lineToRelative(-2.35f, -2.3f)
                lineToRelative(3.25f, -0.46f)
                arcToRelative(0.9f, 0.9f, 0f, false, false, 0.68f, -0.5f)
                lineTo(8f, 2.73f)
                lineToRelative(1.2f, 2.42f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 1.04f, -0.14f)
                lineTo(8.81f, 2.1f)
                close()
                moveTo(5f, 10.5f)
                verticalLineToRelative(-0.1f)
                verticalLineToRelative(0.2f)
                verticalLineToRelative(-0.1f)
                close()
                moveToRelative(10f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, -9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 9f, 0f)
                close()
                moveToRelative(-4f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineTo(10f)
                horizontalLineTo(8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineTo(10f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineTo(11f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineTo(11f)
                verticalLineTo(8.5f)
                close()
            }
        }.build()
        return _StarAdd16!!
    }

@Suppress("ObjectPropertyName")
private var _StarAdd16: ImageVector? = null
