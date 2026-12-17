package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CloudCube16: ImageVector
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
                moveTo(8f, 2f)
                arcToRelative(4f, 4f, 0f, false, false, -3.97f, 3.5f)
                arcToRelative(3.25f, 3.25f, 0f, false, false, 0.22f, 6.5f)
                horizontalLineTo(6f)
                verticalLineTo(8.5f)
                arcToRelative(2f, 2f, 0f, false, true, 1.1f, -1.79f)
                lineToRelative(3f, -1.5f)
                arcToRelative(2f, 2f, 0f, false, true, 1.8f, 0f)
                lineToRelative(0.03f, 0.02f)
                arcTo(4f, 4f, 0f, false, false, 8f, 2f)
                close()
                moveToRelative(6.45f, 5.6f)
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
