package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowReplyAll48: ImageVector
    get() {
        if (_ArrowReplyAll48 != null) {
            return _ArrowReplyAll48!!
        }
        _ArrowReplyAll48 = ImageVector.Builder(
            name = "ArrowReplyAll48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17.56f, 8.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 2.12f)
                lineTo(7.62f, 20.5f)
                lineToRelative(9.94f, 9.94f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, 2.12f)
                lineToRelative(-11f, -11f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -2.12f)
                lineToRelative(11f, -11f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, 0f)
                close()
                moveToRelative(9f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 2.12f)
                lineTo(18.12f, 19f)
                horizontalLineToRelative(6.38f)
                arcTo(19.5f, 19.5f, 0f, false, true, 44f, 38.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -3f, 0f)
                arcTo(16.5f, 16.5f, 0f, false, false, 24.5f, 22f)
                horizontalLineToRelative(-6.38f)
                lineToRelative(8.44f, 8.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -2.12f, 2.12f)
                lineToRelative(-11f, -11f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -2.12f)
                lineToRelative(11f, -11f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 2.12f, 0f)
                close()
            }
        }.build()
        return _ArrowReplyAll48!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowReplyAll48: ImageVector? = null
