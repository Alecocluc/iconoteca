package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.FilterDrama: ImageVector
    get() {
        if (_FilterDrama != null) {
            return _FilterDrama!!
        }
        _FilterDrama = ImageVector.Builder(
            name = "FilterDrama",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(251f, 800f)
                quadTo(163f, 800f, 101.5f, 738.5f)
                quadTo(40f, 677f, 40f, 589f)
                quadTo(40f, 514f, 92.5f, 461.5f)
                quadTo(145f, 409f, 220f, 409f)
                quadTo(288f, 409f, 338f, 448.5f)
                quadTo(388f, 488f, 398f, 552f)
                quadTo(400f, 564f, 408.5f, 572f)
                quadTo(417f, 580f, 428f, 580f)
                quadTo(442f, 580f, 451f, 570.5f)
                quadTo(460f, 561f, 458f, 549f)
                quadTo(447f, 474f, 386.5f, 415f)
                quadTo(326f, 356f, 225f, 349f)
                quadTo(250f, 267f, 322f, 213.5f)
                quadTo(394f, 160f, 481f, 160f)
                quadTo(593f, 160f, 670.5f, 242.5f)
                quadTo(748f, 325f, 748f, 438f)
                lineTo(748f, 462f)
                quadTo(822f, 462f, 871f, 510f)
                quadTo(920f, 558f, 920f, 631f)
                quadTo(920f, 700f, 870f, 750f)
                quadTo(820f, 800f, 751f, 800f)
                lineTo(251f, 800f)
                close()
            }
        }.build()
        return _FilterDrama!!
    }

@Suppress("ObjectPropertyName")
private var _FilterDrama: ImageVector? = null
