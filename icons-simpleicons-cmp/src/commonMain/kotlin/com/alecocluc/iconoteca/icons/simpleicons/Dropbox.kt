package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Dropbox: ImageVector
    get() {
        if (_Dropbox != null) {
            return _Dropbox!!
        }
        _Dropbox = ImageVector.Builder(
            name = "Dropbox",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 1.807f)
                lineTo(0f, 5.629f)
                lineToRelative(6f, 3.822f)
                lineToRelative(6.001f, -3.822f)
                lineTo(6f, 1.807f)
                close()
                moveTo(18f, 1.807f)
                lineToRelative(-6f, 3.822f)
                lineToRelative(6f, 3.822f)
                lineToRelative(6f, -3.822f)
                lineToRelative(-6f, -3.822f)
                close()
                moveTo(0f, 13.274f)
                lineToRelative(6f, 3.822f)
                lineToRelative(6.001f, -3.822f)
                lineTo(6f, 9.452f)
                lineToRelative(-6f, 3.822f)
                close()
                moveTo(18f, 9.452f)
                lineToRelative(-6f, 3.822f)
                lineToRelative(6f, 3.822f)
                lineToRelative(6f, -3.822f)
                lineToRelative(-6f, -3.822f)
                close()
                moveTo(6f, 18.371f)
                lineToRelative(6.001f, 3.822f)
                lineToRelative(6f, -3.822f)
                lineToRelative(-6f, -3.822f)
                lineTo(6f, 18.371f)
                close()
            }
        }.build()
        return _Dropbox!!
    }

@Suppress("ObjectPropertyName")
private var _Dropbox: ImageVector? = null
