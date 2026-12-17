package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.MobileHandLeft: ImageVector
    get() {
        if (_MobileHandLeft != null) {
            return _MobileHandLeft!!
        }
        _MobileHandLeft = ImageVector.Builder(
            name = "MobileHandLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(740f, 820f)
                lineTo(740f, 540f)
                lineTo(740f, 606f)
                lineTo(740f, 140f)
                lineTo(740f, 820f)
                close()
                moveTo(270f, 920f)
                quadTo(207f, 920f, 163.5f, 876.5f)
                quadTo(120f, 833f, 120f, 770f)
                lineTo(120f, 452f)
                lineTo(282f, 290f)
                lineTo(342f, 290f)
                lineTo(342f, 661f)
                lineTo(529f, 585f)
                lineTo(591f, 649f)
                lineTo(394f, 884f)
                quadTo(379f, 902f, 357.5f, 911f)
                quadTo(336f, 920f, 313f, 920f)
                lineTo(270f, 920f)
                close()
                moveTo(397f, 880f)
                lineTo(448f, 820f)
                lineTo(740f, 820f)
                lineTo(740f, 140f)
                lineTo(342f, 140f)
                lineTo(342f, 290f)
                lineTo(282f, 290f)
                lineTo(282f, 80f)
                lineTo(800f, 80f)
                lineTo(800f, 880f)
                lineTo(397f, 880f)
                close()
                moveTo(562.5f, 271.5f)
                quadTo(571f, 263f, 571f, 250f)
                quadTo(571f, 237f, 562.5f, 228.5f)
                quadTo(554f, 220f, 541f, 220f)
                quadTo(528f, 220f, 519.5f, 228.5f)
                quadTo(511f, 237f, 511f, 250f)
                quadTo(511f, 263f, 519.5f, 271.5f)
                quadTo(528f, 280f, 541f, 280f)
                quadTo(554f, 280f, 562.5f, 271.5f)
                close()
                moveTo(270f, 860f)
                lineTo(312f, 860f)
                quadTo(323f, 860f, 333.5f, 855.5f)
                quadTo(344f, 851f, 351f, 842f)
                lineTo(503f, 659f)
                lineTo(282f, 759f)
                lineTo(282f, 376f)
                lineTo(180f, 478f)
                lineTo(180f, 770f)
                quadTo(180f, 807f, 206f, 833.5f)
                quadTo(232f, 860f, 270f, 860f)
                close()
            }
        }.build()
        return _MobileHandLeft!!
    }

@Suppress("ObjectPropertyName")
private var _MobileHandLeft: ImageVector? = null
