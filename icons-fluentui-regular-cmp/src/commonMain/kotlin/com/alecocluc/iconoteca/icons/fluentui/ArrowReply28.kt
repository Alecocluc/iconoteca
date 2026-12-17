package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowReply28: ImageVector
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
                moveTo(10.28f, 6.28f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-6f, 6f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(6f, 6f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineTo(5.56f, 12.5f)
                horizontalLineToRelative(9.19f)
                arcToRelative(8.75f, 8.75f, 0f, false, true, 8.75f, 8.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                curveTo(25f, 15.59f, 20.41f, 11f, 14.75f, 11f)
                horizontalLineTo(5.56f)
                lineToRelative(4.72f, -4.72f)
                close()
            }
        }.build()
        return _ArrowReply28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowReply28: ImageVector? = null
