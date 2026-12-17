package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChatEmpty24: ImageVector
    get() {
        if (_ChatEmpty24 != null) {
            return _ChatEmpty24!!
        }
        _ChatEmpty24 = ImageVector.Builder(
            name = "ChatEmpty24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 12f)
                arcToRelative(10f, 10f, 0f, true, false, -18.86f, 4.65f)
                lineToRelative(-1.11f, 4.29f)
                arcToRelative(0.85f, 0.85f, 0f, false, false, 1.04f, 1.04f)
                lineToRelative(4.29f, -1.12f)
                arcTo(10f, 10f, 0f, false, false, 22f, 12f)
                close()
            }
        }.build()
        return _ChatEmpty24!!
    }

@Suppress("ObjectPropertyName")
private var _ChatEmpty24: ImageVector? = null
