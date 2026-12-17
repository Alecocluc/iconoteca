package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudCube16: ImageVector
    get() {
        if (_CloudCube16 != null) {
            return _CloudCube16!!
        }
        _CloudCube16 = ImageVector.Builder(
            name = "CloudCube16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 5.83f, -1f)
                arcToRelative(2f, 2f, 0f, false, true, 1.06f, 0.21f)
                lineToRelative(0.04f, 0.02f)
                arcToRelative(4f, 4f, 0f, false, false, -7.9f, 0.28f)
                arcTo(3.25f, 3.25f, 0f, false, false, 4.25f, 12f)
                horizontalLineTo(6f)
                verticalLineToRelative(-1f)
                horizontalLineTo(4.25f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, 0f, -4.5f)
                horizontalLineToRelative(0.25f)
                arcTo(0.5f, 0.5f, 0f, false, false, 5f, 6f)
                close()
                moveToRelative(9.45f, 1.6f)
                lineToRelative(-3f, -1.5f)
                arcToRelative(1f, 1f, 0f, false, false, -0.9f, 0f)
                lineToRelative(-3f, 1.5f)
                arcToRelative(1f, 1f, 0f, false, false, -0.55f, 0.9f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, false, 0.55f, 0.9f)
                lineToRelative(3f, 1.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0.9f, 0f)
                lineToRelative(3f, -1.5f)
                arcToRelative(1f, 1f, 0f, false, false, 0.55f, -0.9f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, false, -0.55f, -0.9f)
                close()
                moveTo(8.04f, 8.74f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.66f, -0.26f)
                lineToRelative(2.3f, 0.99f)
                lineToRelative(2.3f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.4f, 0.93f)
                lineToRelative(-2.2f, 0.94f)
                verticalLineTo(13f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                verticalLineToRelative(-2.67f)
                lineToRelative(-2.2f, -0.94f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.26f, -0.66f)
                close()
            }
        }.build()
        return _CloudCube16!!
    }

@Suppress("ObjectPropertyName")
private var _CloudCube16: ImageVector? = null
