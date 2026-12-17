package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Diamond48: ImageVector
    get() {
        if (_Diamond48 != null) {
            return _Diamond48!!
        }
        _Diamond48 = ImageVector.Builder(
            name = "Diamond48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.58f, 4.83f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, 8.84f, 0f)
                lineToRelative(14.75f, 14.75f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, 0f, 8.84f)
                lineTo(28.42f, 43.17f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, -8.84f, 0f)
                lineTo(4.83f, 28.42f)
                arcToRelative(6.25f, 6.25f, 0f, false, true, 0f, -8.84f)
                lineTo(19.58f, 4.83f)
                close()
                moveToRelative(7.07f, 1.77f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -5.3f, 0f)
                lineTo(6.6f, 21.35f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 0f, 5.3f)
                lineToRelative(14.75f, 14.76f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 5.3f, 0f)
                lineToRelative(14.76f, -14.76f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 0f, -5.3f)
                lineTo(26.65f, 6.6f)
                close()
            }
        }.build()
        return _Diamond48!!
    }

@Suppress("ObjectPropertyName")
private var _Diamond48: ImageVector? = null
