package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.ArrowReply32: ImageVector
    get() {
        if (_ArrowReply32 != null) {
            return _ArrowReply32!!
        }
        _ArrowReply32 = ImageVector.Builder(
            name = "ArrowReply32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.85f, 6.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineToRelative(-7f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(7f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineTo(4.71f, 14f)
                horizontalLineTo(16.5f)
                arcTo(11.5f, 11.5f, 0f, false, true, 28f, 25.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                curveTo(29f, 18.6f, 23.4f, 13f, 16.5f, 13f)
                horizontalLineTo(4.7f)
                lineToRelative(6.15f, -6.15f)
                close()
            }
        }.build()
        return _ArrowReply32!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowReply32: ImageVector? = null
