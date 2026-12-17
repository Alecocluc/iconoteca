package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClipboardTextLtr32: ImageVector
    get() {
        if (_ClipboardTextLtr32 != null) {
            return _ClipboardTextLtr32!!
        }
        _ClipboardTextLtr32 = ImageVector.Builder(
            name = "ClipboardTextLtr32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.83f, 4f)
                horizontalLineToRelative(1.67f)
                arcTo(3.5f, 3.5f, 0f, false, true, 27f, 7.5f)
                verticalLineToRelative(19f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineToRelative(-15f)
                arcTo(3.5f, 3.5f, 0f, false, true, 5f, 26.5f)
                verticalLineToRelative(-19f)
                arcTo(3.5f, 3.5f, 0f, false, true, 8.5f, 4f)
                horizontalLineToRelative(1.67f)
                arcTo(3f, 3f, 0f, false, true, 13f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(3f, 3f, 0f, false, true, 2.83f, 2f)
                close()
                moveTo(19f, 4f)
                horizontalLineToRelative(-6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                close()
                moveToRelative(-8f, 8f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(11f)
                close()
                moveToRelative(-1f, 6f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                close()
                moveToRelative(1f, 4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-8f)
                close()
            }
        }.build()
        return _ClipboardTextLtr32!!
    }

@Suppress("ObjectPropertyName")
private var _ClipboardTextLtr32: ImageVector? = null
