package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowReply48: ImageVector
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
                moveTo(17.13f, 10.13f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -1.76f, -1.76f)
                lineToRelative(-11f, 11f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 1.76f)
                lineToRelative(11f, 11f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 1.76f, -1.76f)
                lineTo(8.27f, 21.5f)
                horizontalLineToRelative(16.98f)
                curveToRelative(8.97f, 0f, 16.25f, 7.28f, 16.25f, 16.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                curveTo(44f, 27.39f, 35.6f, 19f, 25.25f, 19f)
                horizontalLineTo(8.27f)
                lineToRelative(8.86f, -8.87f)
                close()
            }
        }.build()
        return _ArrowReply48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowReply48: ImageVector? = null
