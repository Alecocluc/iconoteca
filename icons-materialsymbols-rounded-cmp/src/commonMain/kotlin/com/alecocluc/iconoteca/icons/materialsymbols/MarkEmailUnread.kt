package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.MarkEmailUnread: ImageVector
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
                lineTo(539f, 160f)
                quadTo(551.75f, 160f, 560.38f, 169f)
                quadTo(569f, 178f, 568f, 191f)
                quadTo(567f, 203f, 558.66f, 211.5f)
                quadTo(550.33f, 220f, 538f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 415f)
                quadTo(820f, 402.25f, 828.68f, 393.62f)
                quadTo(837.35f, 385f, 850.18f, 385f)
                quadTo(863f, 385f, 871.5f, 393.62f)
                quadTo(880f, 402.25f, 880f, 415f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 220f)
                lineTo(140f, 740f)
                lineTo(140f, 220f)
                close()
                moveTo(480f, 438f)
                lineTo(617f, 349f)
                quadTo(627f, 342f, 636.38f, 345.15f)
                quadTo(645.75f, 348.3f, 651f, 356f)
                quadTo(656f, 364f, 655.5f, 373.5f)
                quadTo(655f, 383f, 644f, 390f)
                lineTo(496f, 487f)
                quadTo(488.5f, 492f, 480.25f, 492f)
                quadTo(472f, 492f, 464f, 487f)
                lineTo(140f, 279f)
                lineTo(140f, 220f)
                lineTo(480f, 438f)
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
