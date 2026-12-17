package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChatEmpty32: ImageVector
    get() {
        if (_ChatEmpty32 != null) {
            return _ChatEmpty32!!
        }
        _ChatEmpty32 = ImageVector.Builder(
            name = "ChatEmpty32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 16f)
                arcToRelative(14f, 14f, 0f, true, true, 7.44f, 12.37f)
                lineToRelative(-5.53f, 1.57f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.85f, -1.85f)
                lineToRelative(1.57f, -5.53f)
                arcTo(13.94f, 13.94f, 0f, false, true, 2f, 16f)
                close()
            }
        }.build()
        return _ChatEmpty32!!
    }

@Suppress("ObjectPropertyName")
private var _ChatEmpty32: ImageVector? = null
