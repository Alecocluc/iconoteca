package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ChatArrowBackDown48: ImageVector
    get() {
        if (_ChatArrowBackDown48 != null) {
            return _ChatArrowBackDown48!!
        }
        _ChatArrowBackDown48 = ImageVector.Builder(
            name = "ChatArrowBackDown48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 24f)
                arcToRelative(20f, 20f, 0f, true, true, 39.94f, 1.62f)
                arcToRelative(13f, 13f, 0f, true, false, -18.32f, 18.32f)
                arcToRelative(19.92f, 19.92f, 0f, false, true, -11.15f, -2.35f)
                lineToRelative(-8.24f, 2.34f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -2.16f, -2.16f)
                lineToRelative(2.34f, -8.24f)
                arcTo(19.92f, 19.92f, 0f, false, true, 4f, 24f)
                close()
                moveToRelative(41f, 10f)
                arcToRelative(11f, 11f, 0f, true, false, -22f, 0f)
                arcToRelative(11f, 11f, 0f, false, false, 22f, 0f)
                close()
                moveToRelative(-14.3f, 3.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 1.4f)
                lineToRelative(-3f, -3f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                lineToRelative(3f, -3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 1.4f)
                lineTo(29.42f, 34f)
                horizontalLineTo(35f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineToRelative(-5.59f)
                lineToRelative(1.3f, 1.3f)
                close()
            }
        }.build()
        return _ChatArrowBackDown48!!
    }

@Suppress("ObjectPropertyName")
private var _ChatArrowBackDown48: ImageVector? = null
