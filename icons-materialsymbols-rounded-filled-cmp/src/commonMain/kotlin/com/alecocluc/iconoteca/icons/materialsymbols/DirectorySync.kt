package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.DirectorySync: ImageVector
    get() {
        if (_DirectorySync != null) {
            return _DirectorySync!!
        }
        _DirectorySync = ImageVector.Builder(
            name = "DirectorySync",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 480f)
                quadTo(120f, 330f, 225f, 225f)
                quadTo(330f, 120f, 480f, 120f)
                lineTo(480f, 70f)
                quadTo(480f, 61f, 488f, 56.5f)
                quadTo(496f, 52f, 504f, 58f)
                lineTo(632f, 156f)
                quadTo(644f, 165f, 644f, 180f)
                quadTo(644f, 195f, 632f, 204f)
                lineTo(504f, 302f)
                quadTo(496f, 308f, 488f, 303.5f)
                quadTo(480f, 299f, 480f, 290f)
                lineTo(480f, 240f)
                quadTo(380f, 240f, 310f, 310f)
                quadTo(240f, 380f, 240f, 480f)
                quadTo(240f, 528f, 257.5f, 571.5f)
                quadTo(275f, 615f, 306f, 650f)
                quadTo(316f, 661f, 315.5f, 675.5f)
                quadTo(315f, 690f, 304f, 698f)
                lineTo(268f, 725f)
                quadTo(254f, 736f, 238f, 735f)
                quadTo(222f, 734f, 211f, 721f)
                quadTo(166f, 671f, 143f, 609f)
                quadTo(120f, 547f, 120f, 480f)
                close()
                moveTo(480f, 840f)
                lineTo(480f, 890f)
                quadTo(480f, 899f, 472f, 903.5f)
                quadTo(464f, 908f, 456f, 902f)
                lineTo(328f, 804f)
                quadTo(316f, 795f, 316f, 780f)
                quadTo(316f, 765f, 328f, 756f)
                lineTo(456f, 658f)
                quadTo(464f, 652f, 472f, 656.5f)
                quadTo(480f, 661f, 480f, 670f)
                lineTo(480f, 720f)
                quadTo(580f, 720f, 650f, 650f)
                quadTo(720f, 580f, 720f, 480f)
                quadTo(720f, 432f, 702f, 388.5f)
                quadTo(684f, 345f, 652f, 310f)
                quadTo(642f, 299f, 643f, 284.5f)
                quadTo(644f, 270f, 655f, 262f)
                lineTo(690f, 235f)
                quadTo(703f, 225f, 719.5f, 226f)
                quadTo(736f, 227f, 747f, 239f)
                quadTo(792f, 288f, 816f, 350.5f)
                quadTo(840f, 413f, 840f, 480f)
                quadTo(840f, 630f, 735f, 735f)
                quadTo(630f, 840f, 480f, 840f)
                close()
            }
        }.build()
        return _DirectorySync!!
    }

@Suppress("ObjectPropertyName")
private var _DirectorySync: ImageVector? = null
