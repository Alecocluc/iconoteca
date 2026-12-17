package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MarkEmailUnread: ImageVector
    get() {
        if (_MarkEmailUnread != null) {
            return _MarkEmailUnread!!
        }
        _MarkEmailUnread = ImageVector.Builder(
            name = "MarkEmailUnread",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(682f, 278f)
                quadTo(650f, 246f, 650f, 200f)
                quadTo(650f, 154f, 682f, 122f)
                quadTo(714f, 90f, 760f, 90f)
                quadTo(806f, 90f, 838f, 122f)
                quadTo(870f, 154f, 870f, 200f)
                quadTo(870f, 246f, 838f, 278f)
                quadTo(806f, 310f, 760f, 310f)
                quadTo(714f, 310f, 682f, 278f)
                close()
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(574f, 160f)
                quadTo(571f, 175f, 570f, 190f)
                quadTo(569f, 205f, 571f, 220f)
                quadTo(575f, 255f, 590.5f, 285.5f)
                quadTo(606f, 316f, 631f, 339f)
                lineTo(480f, 438f)
                lineTo(140f, 217f)
                lineTo(140f, 275f)
                lineTo(480f, 498f)
                lineTo(675f, 370f)
                quadTo(695f, 380f, 716f, 385f)
                quadTo(737f, 390f, 760f, 390f)
                quadTo(793f, 390f, 823.5f, 379f)
                quadTo(854f, 368f, 880f, 347f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
            }
        }.build()
        return _MarkEmailUnread!!
    }

@Suppress("ObjectPropertyName")
private var _MarkEmailUnread: ImageVector? = null
