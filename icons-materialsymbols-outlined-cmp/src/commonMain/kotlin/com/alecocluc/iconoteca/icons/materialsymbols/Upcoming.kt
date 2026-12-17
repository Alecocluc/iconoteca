package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Upcoming: ImageVector
    get() {
        if (_Upcoming != null) {
            return _Upcoming!!
        }
        _Upcoming = ImageVector.Builder(
            name = "Upcoming",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 840f)
                quadTo(116f, 840f, 98f, 822f)
                quadTo(80f, 804f, 80f, 780f)
                lineTo(80f, 565f)
                quadTo(80f, 541f, 98f, 523f)
                quadTo(116f, 505f, 140f, 505f)
                lineTo(351f, 505f)
                quadTo(351f, 559f, 388.68f, 595.5f)
                quadTo(426.35f, 632f, 480.18f, 632f)
                quadTo(534f, 632f, 571.5f, 595.5f)
                quadTo(609f, 559f, 609f, 505f)
                lineTo(820f, 505f)
                quadTo(844f, 505f, 862f, 523f)
                quadTo(880f, 541f, 880f, 565f)
                lineTo(880f, 780f)
                quadTo(880f, 804f, 862f, 822f)
                quadTo(844f, 840f, 820f, 840f)
                lineTo(140f, 840f)
                close()
                moveTo(140f, 780f)
                lineTo(820f, 780f)
                lineTo(820f, 565f)
                lineTo(656f, 565f)
                quadTo(638f, 622f, 590.5f, 657f)
                quadTo(543f, 692f, 480f, 692f)
                quadTo(417f, 692f, 367.5f, 657f)
                quadTo(318f, 622f, 304f, 565f)
                lineTo(140f, 565f)
                lineTo(140f, 780f)
                close()
                moveTo(713f, 425f)
                lineTo(670f, 382f)
                lineTo(805f, 247f)
                lineTo(848f, 290f)
                lineTo(713f, 425f)
                close()
                moveTo(247f, 425f)
                lineTo(112f, 290f)
                lineTo(155f, 247f)
                lineTo(290f, 382f)
                lineTo(247f, 425f)
                close()
                moveTo(450f, 307f)
                lineTo(450f, 120f)
                lineTo(510f, 120f)
                lineTo(510f, 307f)
                lineTo(450f, 307f)
                close()
                moveTo(140f, 780f)
                lineTo(820f, 780f)
                lineTo(140f, 780f)
                close()
            }
        }.build()
        return _Upcoming!!
    }

@Suppress("ObjectPropertyName")
private var _Upcoming: ImageVector? = null
