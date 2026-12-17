package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.MarkAsUnread: ImageVector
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
                moveTo(140f, 681f)
                quadTo(117f, 676f, 98.5f, 659.84f)
                quadTo(80f, 643.69f, 80f, 621f)
                lineTo(80f, 278f)
                quadTo(80f, 266f, 85f, 255.5f)
                quadTo(90f, 245f, 104f, 238f)
                lineTo(397f, 93f)
                quadTo(410f, 87f, 424f, 87f)
                quadTo(438f, 87f, 451f, 94f)
                lineTo(731f, 238f)
                quadTo(740f, 245f, 749f, 258.5f)
                quadTo(758f, 272f, 761f, 283f)
                lineTo(687f, 283f)
                lineTo(424f, 147f)
                lineTo(140f, 288f)
                lineTo(140f, 681f)
                close()
                moveTo(230f, 840f)
                quadTo(206f, 840f, 188f, 821.5f)
                quadTo(170f, 803f, 170f, 780f)
                lineTo(170f, 373f)
                quadTo(170f, 350f, 188f, 331.5f)
                quadTo(206f, 313f, 230f, 313f)
                lineTo(820f, 313f)
                quadTo(843f, 313f, 861.5f, 331.5f)
                quadTo(880f, 350f, 880f, 373f)
                lineTo(880f, 780f)
                quadTo(880f, 803f, 861.5f, 821.5f)
                quadTo(843f, 840f, 820f, 840f)
                lineTo(230f, 840f)
                close()
                moveTo(499f, 569f)
                lineTo(230f, 437f)
                lineTo(230f, 780f)
                lineTo(820f, 780f)
                lineTo(820f, 437f)
                lineTo(551f, 569f)
                quadTo(538f, 575f, 525f, 575f)
                quadTo(512f, 575f, 499f, 569f)
                close()
                moveTo(525f, 515f)
                lineTo(814f, 373f)
                lineTo(236f, 373f)
                lineTo(525f, 515f)
                close()
                moveTo(820f, 373f)
                lineTo(230f, 373f)
                lineTo(820f, 373f)
                close()
            }
        }.build()
        return _MarkAsUnread!!
    }

@Suppress("ObjectPropertyName")
private var _MarkAsUnread: ImageVector? = null
