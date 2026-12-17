package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FreeCancellation: ImageVector
    get() {
        if (_FreeCancellation != null) {
            return _FreeCancellation!!
        }
        _FreeCancellation = ImageVector.Builder(
            name = "FreeCancellation",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(662f, 900f)
                lineTo(520f, 758f)
                lineTo(562f, 716f)
                lineTo(661f, 815f)
                lineTo(845f, 631f)
                lineTo(887f, 674f)
                lineTo(662f, 900f)
                close()
                moveTo(289f, 673f)
                lineTo(247f, 631f)
                lineTo(318f, 560f)
                lineTo(247f, 489f)
                lineTo(289f, 447f)
                lineTo(360f, 518f)
                lineTo(431f, 447f)
                lineTo(473f, 489f)
                lineTo(402f, 560f)
                lineTo(473f, 631f)
                lineTo(431f, 673f)
                lineTo(360f, 602f)
                lineTo(289f, 673f)
                close()
                moveTo(180f, 880f)
                quadTo(156f, 880f, 138f, 862f)
                quadTo(120f, 844f, 120f, 820f)
                lineTo(120f, 200f)
                quadTo(120f, 176f, 138f, 158f)
                quadTo(156f, 140f, 180f, 140f)
                lineTo(245f, 140f)
                lineTo(245f, 80f)
                lineTo(310f, 80f)
                lineTo(310f, 140f)
                lineTo(650f, 140f)
                lineTo(650f, 80f)
                lineTo(715f, 80f)
                lineTo(715f, 140f)
                lineTo(780f, 140f)
                quadTo(804f, 140f, 822f, 158f)
                quadTo(840f, 176f, 840f, 200f)
                lineTo(840f, 552f)
                lineTo(780f, 612f)
                lineTo(780f, 390f)
                lineTo(180f, 390f)
                lineTo(180f, 820f)
                lineTo(497f, 820f)
                lineTo(557f, 880f)
                lineTo(180f, 880f)
                close()
                moveTo(180f, 330f)
                lineTo(780f, 330f)
                lineTo(780f, 200f)
                lineTo(180f, 200f)
                lineTo(180f, 330f)
                close()
                moveTo(180f, 330f)
                lineTo(180f, 200f)
                lineTo(180f, 330f)
                close()
            }
        }.build()
        return _FreeCancellation!!
    }

@Suppress("ObjectPropertyName")
private var _FreeCancellation: ImageVector? = null
