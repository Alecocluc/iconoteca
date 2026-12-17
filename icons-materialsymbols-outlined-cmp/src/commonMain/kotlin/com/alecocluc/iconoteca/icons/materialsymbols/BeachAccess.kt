package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.BeachAccess: ImageVector
    get() {
        if (_BeachAccess != null) {
            return _BeachAccess!!
        }
        _BeachAccess = ImageVector.Builder(
            name = "BeachAccess",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(794f, 832f)
                lineTo(531f, 569f)
                lineTo(577f, 523f)
                lineTo(840f, 786f)
                lineTo(794f, 832f)
                close()
                moveTo(224f, 786f)
                quadTo(171f, 728f, 145.5f, 657.5f)
                quadTo(120f, 587f, 120f, 514f)
                quadTo(120f, 436f, 149f, 362f)
                quadTo(178f, 288f, 237f, 229f)
                quadTo(296f, 170f, 370.5f, 141f)
                quadTo(445f, 112f, 523f, 112f)
                quadTo(596f, 112f, 666.5f, 137.5f)
                quadTo(737f, 163f, 794f, 216f)
                lineTo(224f, 786f)
                close()
                moveTo(227f, 697f)
                lineTo(296f, 627f)
                quadTo(280f, 605f, 264f, 579.5f)
                quadTo(248f, 554f, 234.5f, 525.5f)
                quadTo(221f, 497f, 212f, 466.5f)
                quadTo(203f, 436f, 200f, 404f)
                quadTo(173f, 478f, 181.5f, 555f)
                quadTo(190f, 632f, 227f, 697f)
                close()
                moveTo(344f, 582f)
                lineTo(590f, 334f)
                quadTo(544f, 298f, 496.5f, 277.5f)
                quadTo(449f, 257f, 406f, 250.5f)
                quadTo(363f, 244f, 329.5f, 250.5f)
                quadTo(296f, 257f, 278f, 275f)
                quadTo(260f, 293f, 255f, 326.5f)
                quadTo(250f, 360f, 257.5f, 401.5f)
                quadTo(265f, 443f, 286.5f, 489.5f)
                quadTo(308f, 536f, 344f, 582f)
                close()
                moveTo(635f, 288f)
                lineTo(707f, 219f)
                quadTo(641f, 177f, 563.5f, 170f)
                quadTo(486f, 163f, 412f, 192f)
                quadTo(442f, 195f, 471.5f, 204f)
                quadTo(501f, 213f, 529.5f, 225.5f)
                quadTo(558f, 238f, 584.5f, 254f)
                quadTo(611f, 270f, 635f, 288f)
                close()
            }
        }.build()
        return _BeachAccess!!
    }

@Suppress("ObjectPropertyName")
private var _BeachAccess: ImageVector? = null
