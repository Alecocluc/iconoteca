package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowReply20: ImageVector
    get() {
        if (_ArrowReply20 != null) {
            return _ArrowReply20!!
        }
        _ArrowReply20 = ImageVector.Builder(
            name = "ArrowReply20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.35f, 3.65f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineTo(3.71f, 8f)
                horizontalLineToRelative(6.79f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 7.5f, 7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                arcTo(6.5f, 6.5f, 0f, false, false, 10.5f, 9f)
                horizontalLineTo(3.7f)
                lineToRelative(3.65f, 3.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-4.5f, -4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(4.5f, -4.5f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                close()
            }
        }.build()
        return _ArrowReply20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowReply20: ImageVector? = null
