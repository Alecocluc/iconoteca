package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MarkAsUnread: ImageVector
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
                quadTo(117f, 676f, 98.5f, 660f)
                quadTo(80f, 644f, 80f, 621f)
                lineTo(80f, 278f)
                quadTo(80f, 266f, 85f, 255.5f)
                quadTo(90f, 245f, 104f, 238f)
                lineTo(424f, 80f)
                lineTo(731f, 238f)
                quadTo(740f, 245f, 749f, 258.5f)
                quadTo(758f, 272f, 761f, 283f)
                lineTo(687f, 283f)
                lineTo(424f, 147f)
                lineTo(140f, 288f)
                lineTo(140f, 681f)
                close()
                moveTo(230f, 840f)
                quadTo(205f, 840f, 187.5f, 822.5f)
                quadTo(170f, 805f, 170f, 780f)
                lineTo(170f, 373f)
                quadTo(170f, 348f, 187.5f, 330.5f)
                quadTo(205f, 313f, 230f, 313f)
                lineTo(820f, 313f)
                quadTo(845f, 313f, 862.5f, 330.5f)
                quadTo(880f, 348f, 880f, 373f)
                lineTo(880f, 780f)
                quadTo(880f, 805f, 862.5f, 822.5f)
                quadTo(845f, 840f, 820f, 840f)
                lineTo(230f, 840f)
                close()
                moveTo(525f, 582f)
                lineTo(820f, 437f)
                lineTo(820f, 373f)
                lineTo(525f, 515f)
                lineTo(230f, 373f)
                lineTo(230f, 437f)
                lineTo(525f, 582f)
                close()
            }
        }.build()
        return _MarkAsUnread!!
    }

@Suppress("ObjectPropertyName")
private var _MarkAsUnread: ImageVector? = null
