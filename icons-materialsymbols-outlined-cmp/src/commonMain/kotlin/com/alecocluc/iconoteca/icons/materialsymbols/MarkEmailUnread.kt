package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.MarkEmailUnread: ImageVector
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
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(574f, 160f)
                quadTo(571f, 175f, 570f, 190f)
                quadTo(569f, 205f, 571f, 220f)
                lineTo(145f, 220f)
                lineTo(480f, 438f)
                lineTo(631f, 340f)
                quadTo(641f, 349f, 652f, 356.67f)
                quadTo(663f, 364.35f, 675f, 370f)
                lineTo(480f, 498f)
                lineTo(140f, 275f)
                lineTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 380f)
                quadTo(836.79f, 375.22f, 851.4f, 366.61f)
                quadTo(866f, 358f, 880f, 347f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(140f, 220f)
                close()
                moveTo(682f, 277.88f)
                quadTo(650f, 245.76f, 650f, 199.88f)
                quadTo(650f, 154f, 682.12f, 122f)
                quadTo(714.24f, 90f, 760.12f, 90f)
                quadTo(806f, 90f, 838f, 122.12f)
                quadTo(870f, 154.24f, 870f, 200.12f)
                quadTo(870f, 246f, 837.88f, 278f)
                quadTo(805.76f, 310f, 759.88f, 310f)
                quadTo(714f, 310f, 682f, 277.88f)
                close()
            }
        }.build()
        return _MarkEmailUnread!!
    }

@Suppress("ObjectPropertyName")
private var _MarkEmailUnread: ImageVector? = null
