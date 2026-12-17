package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextAsterisk20: ImageVector
    get() {
        if (_TextAsterisk20 != null) {
            return _TextAsterisk20!!
        }
        _TextAsterisk20 = ImageVector.Builder(
            name = "TextAsterisk20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(6.3f)
                lineTo(5.05f, 4.33f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.71f)
                lineTo(8.78f, 9.5f)
                horizontalLineTo(2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(6.3f)
                lineToRelative(-4.46f, 4.45f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.71f, 0.7f)
                lineToRelative(4.45f, -4.44f)
                verticalLineToRelative(6.29f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-6.3f)
                lineToRelative(4.45f, 4.46f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.71f)
                lineToRelative(-4.44f, -4.45f)
                horizontalLineToRelative(6.29f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-6.3f)
                lineToRelative(4.46f, -4.45f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.71f, -0.7f)
                lineTo(10.5f, 8.78f)
                verticalLineTo(2.5f)
                close()
            }
        }.build()
        return _TextAsterisk20!!
    }

@Suppress("ObjectPropertyName")
private var _TextAsterisk20: ImageVector? = null
