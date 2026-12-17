package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.MarkAsUnread: ImageVector
    get() {
        if (_MarkAsUnread != null) {
            return _MarkAsUnread!!
        }
        _MarkAsUnread = ImageVector.Builder(
            name = "MarkAsUnread",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 681f)
                lineTo(80f, 250f)
                lineTo(424f, 80f)
                lineTo(818f, 283f)
                lineTo(687f, 283f)
                lineTo(424f, 147f)
                lineTo(140f, 288f)
                lineTo(140f, 681f)
                lineTo(80f, 681f)
                close()
                moveTo(170f, 840f)
                lineTo(170f, 313f)
                lineTo(880f, 313f)
                lineTo(880f, 840f)
                lineTo(170f, 840f)
                close()
                moveTo(525f, 582f)
                lineTo(230f, 437f)
                lineTo(230f, 780f)
                lineTo(820f, 780f)
                lineTo(820f, 437f)
                lineTo(525f, 582f)
                close()
                moveTo(525f, 515f)
                lineTo(814f, 373f)
                lineTo(236f, 373f)
                lineTo(525f, 515f)
                close()
                moveTo(841f, 373f)
                lineTo(209f, 373f)
                lineTo(841f, 373f)
                close()
            }
        }.build()
        return _MarkAsUnread!!
    }

@Suppress("ObjectPropertyName")
private var _MarkAsUnread: ImageVector? = null
