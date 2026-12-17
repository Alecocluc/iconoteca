package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowReplyDown24: ImageVector
    get() {
        if (_ArrowReplyDown24 != null) {
            return _ArrowReplyDown24!!
        }
        _ArrowReplyDown24 = ImageVector.Builder(
            name = "ArrowReplyDown24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.7f, 8.7f)
                arcTo(1f, 1f, 0f, true, false, 8.3f, 7.3f)
                lineToRelative(-5f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.4f)
                lineToRelative(5f, 5f)
                arcToRelative(1f, 1f, 0f, true, false, 1.41f, -1.4f)
                lineTo(6.41f, 14f)
                horizontalLineTo(13f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -7.75f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, -5.78f, 6f)
                horizontalLineTo(6.41f)
                lineToRelative(3.3f, -3.3f)
                close()
            }
        }.build()
        return _ArrowReplyDown24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowReplyDown24: ImageVector? = null
