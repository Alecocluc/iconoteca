package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowReplyAll32: ImageVector
    get() {
        if (_ArrowReplyAll32 != null) {
            return _ArrowReplyAll32!!
        }
        _ArrowReplyAll32 = ImageVector.Builder(
            name = "ArrowReplyAll32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.7f, 6.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineTo(5.42f, 14f)
                lineToRelative(6.3f, 6.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 1.4f)
                lineToRelative(-7f, -7f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                lineToRelative(7f, -7f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 0f)
                close()
                moveToRelative(6f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, 1.4f)
                lineTo(12.42f, 13f)
                horizontalLineTo(17f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(10f, 10f, 0f, false, false, -10f, -10f)
                horizontalLineToRelative(-4.59f)
                lineToRelative(5.3f, 5.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 1.4f)
                lineToRelative(-7f, -7f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                lineToRelative(7f, -7f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 0f)
                close()
            }
        }.build()
        return _ArrowReplyAll32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowReplyAll32: ImageVector? = null
