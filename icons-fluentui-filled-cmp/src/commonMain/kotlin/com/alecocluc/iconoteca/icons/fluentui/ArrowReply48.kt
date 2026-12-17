package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowReply48: ImageVector
    get() {
        if (_ArrowReply48 != null) {
            return _ArrowReply48!!
        }
        _ArrowReply48 = ImageVector.Builder(
            name = "ArrowReply48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.56f, 10.56f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.12f, -2.12f)
                lineToRelative(-11f, 11f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 2.12f)
                lineToRelative(11f, 11f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.12f, -2.12f)
                lineTo(9.12f, 22f)
                horizontalLineTo(24.5f)
                arcTo(16.5f, 16.5f, 0f, false, true, 41f, 38.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                arcTo(19.5f, 19.5f, 0f, false, false, 24.5f, 19f)
                horizontalLineTo(9.12f)
                lineToRelative(8.44f, -8.44f)
                close()
            }
        }.build()
        return _ArrowReply48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowReply48: ImageVector? = null
