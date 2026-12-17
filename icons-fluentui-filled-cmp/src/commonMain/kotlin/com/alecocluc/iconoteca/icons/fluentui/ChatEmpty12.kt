package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChatEmpty12: ImageVector
    get() {
        if (_ChatEmpty12 != null) {
            return _ChatEmpty12!!
        }
        _ChatEmpty12 = ImageVector.Builder(
            name = "ChatEmpty12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 1f)
                arcToRelative(5f, 5f, 0f, false, false, -4.39f, 7.4f)
                lineToRelative(-0.59f, 1.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.63f, 0.62f)
                lineToRelative(1.94f, -0.59f)
                arcTo(5f, 5f, 0f, true, false, 6f, 1f)
                close()
            }
        }.build()
        return _ChatEmpty12!!
    }

@Suppress("ObjectPropertyName")
private var _ChatEmpty12: ImageVector? = null
