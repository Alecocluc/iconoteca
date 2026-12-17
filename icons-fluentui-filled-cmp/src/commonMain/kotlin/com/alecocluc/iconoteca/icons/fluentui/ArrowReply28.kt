package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowReply28: ImageVector
    get() {
        if (_ArrowReply28 != null) {
            return _ArrowReply28!!
        }
        _ArrowReply28 = ImageVector.Builder(
            name = "ArrowReply28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.7f, 5.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineTo(6.42f, 11f)
                horizontalLineTo(15f)
                arcToRelative(10f, 10f, 0f, false, true, 10f, 10f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(6.41f)
                lineToRelative(4.3f, 4.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 1.4f)
                lineToRelative(-6f, -6f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                lineToRelative(6f, -6f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 0f)
                close()
            }
        }.build()
        return _ArrowReply28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowReply28: ImageVector? = null
