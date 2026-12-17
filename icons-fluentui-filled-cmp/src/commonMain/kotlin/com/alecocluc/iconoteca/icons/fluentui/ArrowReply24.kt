package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowReply24: ImageVector
    get() {
        if (_ArrowReply24 != null) {
            return _ArrowReply24!!
        }
        _ArrowReply24 = ImageVector.Builder(
            name = "ArrowReply24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.7f, 6.7f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, -1.4f)
                lineToRelative(-5f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.4f)
                lineToRelative(5f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, -1.4f)
                lineTo(6.42f, 12f)
                horizontalLineTo(13f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, 6f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(6.41f)
                lineToRelative(3.3f, -3.3f)
                close()
            }
        }.build()
        return _ArrowReply24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowReply24: ImageVector? = null
