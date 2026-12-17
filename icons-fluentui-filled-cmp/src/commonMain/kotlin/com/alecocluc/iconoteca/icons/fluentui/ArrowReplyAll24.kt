package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowReplyAll24: ImageVector
    get() {
        if (_ArrowReplyAll24 != null) {
            return _ArrowReplyAll24!!
        }
        _ArrowReplyAll24 = ImageVector.Builder(
            name = "ArrowReplyAll24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.7f, 5.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineTo(5.42f, 11f)
                lineToRelative(4.3f, 4.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 1.4f)
                lineToRelative(-5f, -5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                lineToRelative(5f, -5f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 0f)
                close()
                moveToRelative(5f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineTo(11.42f, 10f)
                horizontalLineTo(13f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                horizontalLineToRelative(-1.59f)
                lineToRelative(3.3f, 3.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 1.4f)
                lineToRelative(-5f, -5f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                lineToRelative(5f, -5f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 0f)
                close()
            }
        }.build()
        return _ArrowReplyAll24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowReplyAll24: ImageVector? = null
