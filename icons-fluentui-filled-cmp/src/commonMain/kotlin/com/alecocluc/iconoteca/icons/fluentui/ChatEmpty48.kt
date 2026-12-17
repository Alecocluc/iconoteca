package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChatEmpty48: ImageVector
    get() {
        if (_ChatEmpty48 != null) {
            return _ChatEmpty48!!
        }
        _ChatEmpty48 = ImageVector.Builder(
            name = "ChatEmpty48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 24f)
                arcToRelative(20f, 20f, 0f, true, true, 10.47f, 17.59f)
                lineToRelative(-8.24f, 2.34f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -2.16f, -2.16f)
                lineToRelative(2.34f, -8.24f)
                arcTo(19.92f, 19.92f, 0f, false, true, 4f, 24f)
                close()
            }
        }.build()
        return _ChatEmpty48!!
    }

@Suppress("ObjectPropertyName")
private var _ChatEmpty48: ImageVector? = null
