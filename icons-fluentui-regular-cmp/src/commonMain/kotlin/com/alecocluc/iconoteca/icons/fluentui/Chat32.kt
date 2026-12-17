package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Chat32: ImageVector
    get() {
        if (_Chat32 != null) {
            return _Chat32!!
        }
        _Chat32 = ImageVector.Builder(
            name = "Chat32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 4f)
                arcTo(12f, 12f, 0f, false, false, 5.57f, 21.94f)
                arcToRelative(1f, 1f, 0f, false, true, 0.1f, 0.77f)
                lineToRelative(-1.44f, 5.06f)
                lineToRelative(5.06f, -1.44f)
                arcToRelative(1f, 1f, 0f, false, true, 0.77f, 0.1f)
                arcTo(12f, 12f, 0f, true, false, 16f, 4f)
                close()
                moveTo(2f, 16f)
                arcToRelative(14f, 14f, 0f, true, true, 7.44f, 12.37f)
                lineToRelative(-5.53f, 1.57f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.85f, -1.85f)
                lineToRelative(1.57f, -5.53f)
                arcTo(13.94f, 13.94f, 0f, false, true, 2f, 16f)
                close()
                moveToRelative(8f, -3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(11f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(1f, 5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-6f)
                close()
            }
        }.build()
        return _Chat32!!
    }

@Suppress("ObjectPropertyName")
private var _Chat32: ImageVector? = null
