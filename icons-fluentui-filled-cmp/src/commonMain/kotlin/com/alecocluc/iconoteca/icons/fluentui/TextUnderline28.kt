package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextUnderline28: ImageVector
    get() {
        if (_TextUnderline28 != null) {
            return _TextUnderline28!!
        }
        _TextUnderline28 = ImageVector.Builder(
            name = "TextUnderline28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 22f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(12f)
                close()
                moveTo(19f, 4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(9f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                verticalLineToRelative(9f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
            }
        }.build()
        return _TextUnderline28!!
    }

@Suppress("ObjectPropertyName")
private var _TextUnderline28: ImageVector? = null
