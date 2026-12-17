package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextAsterisk16: ImageVector
    get() {
        if (_TextAsterisk16 != null) {
            return _TextAsterisk16!!
        }
        _TextAsterisk16 = ImageVector.Builder(
            name = "TextAsterisk16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 7.5f)
                horizontalLineTo(9.2f)
                lineToRelative(3.04f, -3.04f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(8.5f, 6.79f)
                verticalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(4.3f)
                lineTo(4.46f, 3.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0.7f)
                lineTo(6.79f, 7.5f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(4.3f)
                lineToRelative(-3.04f, 3.04f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineTo(7.5f, 9.21f)
                verticalLineToRelative(4.29f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineTo(9.2f)
                lineToRelative(3.04f, 3.04f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                lineTo(9.21f, 8.5f)
                horizontalLineToRelative(4.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-0.01f)
                close()
            }
        }.build()
        return _TextAsterisk16!!
    }

@Suppress("ObjectPropertyName")
private var _TextAsterisk16: ImageVector? = null
