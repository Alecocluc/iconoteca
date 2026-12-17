package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.MarkEmailUnread: ImageVector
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
                lineTo(542f, 160f)
                quadTo(555f, 160f, 563f, 169f)
                quadTo(571f, 178f, 570f, 191f)
                lineTo(570f, 205.5f)
                quadTo(570f, 212f, 571f, 220f)
                quadTo(575f, 255f, 590.5f, 285.5f)
                quadTo(606f, 316f, 631f, 339f)
                lineTo(480f, 438f)
                lineTo(177f, 241f)
                quadTo(165f, 233f, 152.5f, 240f)
                quadTo(140f, 247f, 140f, 262f)
                quadTo(140f, 268f, 143f, 273.5f)
                quadTo(146f, 279f, 151f, 282f)
                lineTo(464f, 487f)
                quadTo(472f, 492f, 480f, 492f)
                quadTo(488f, 492f, 496f, 487f)
                lineTo(675f, 370f)
                quadTo(695f, 380f, 716f, 385f)
                quadTo(737f, 390f, 760f, 390f)
                quadTo(783f, 390f, 803.5f, 385f)
                quadTo(824f, 380f, 844f, 370f)
                quadTo(857f, 364f, 868.5f, 370.5f)
                quadTo(880f, 377f, 880f, 390f)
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
