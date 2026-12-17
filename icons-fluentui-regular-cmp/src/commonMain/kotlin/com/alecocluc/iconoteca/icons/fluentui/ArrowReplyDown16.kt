package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowReplyDown16: ImageVector
    get() {
        if (_ArrowReplyDown16 != null) {
            return _ArrowReplyDown16!!
        }
        _ArrowReplyDown16 = ImageVector.Builder(
            name = "ArrowReplyDown16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 3f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                arcTo(5.5f, 5.5f, 0f, false, true, 8.5f, 9f)
                horizontalLineTo(3.7f)
                lineToRelative(2.65f, 2.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-3.5f, -3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(3.5f, -3.5f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, 0.7f)
                lineTo(3.71f, 8f)
                horizontalLineTo(8.5f)
                arcTo(4.5f, 4.5f, 0f, false, false, 13f, 3.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _ArrowReplyDown16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowReplyDown16: ImageVector? = null
