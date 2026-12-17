package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.TypeSpecimen: ImageVector
    get() {
        if (_TypeSpecimen != null) {
            return _TypeSpecimen!!
        }
        _TypeSpecimen = ImageVector.Builder(
            name = "TypeSpecimen",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(455f, 500f)
                lineTo(625f, 500f)
                lineTo(659f, 587f)
                quadTo(661f, 593f, 666.5f, 596.5f)
                quadTo(672f, 600f, 678f, 600f)
                quadTo(689f, 600f, 695f, 591f)
                quadTo(701f, 582f, 697f, 572f)
                lineTo(566f, 252f)
                quadTo(564f, 247f, 559f, 243.5f)
                quadTo(554f, 240f, 548f, 240f)
                lineTo(532f, 240f)
                quadTo(526f, 240f, 521f, 243.5f)
                quadTo(516f, 247f, 514f, 252f)
                lineTo(383f, 572f)
                quadTo(379f, 582f, 385f, 591f)
                quadTo(391f, 600f, 402f, 600f)
                quadTo(408f, 600f, 413.5f, 596.5f)
                quadTo(419f, 593f, 421f, 587f)
                lineTo(455f, 500f)
                close()
                moveTo(469f, 464f)
                lineTo(538f, 286f)
                lineTo(542f, 286f)
                lineTo(611f, 464f)
                lineTo(469f, 464f)
                close()
                moveTo(260f, 760f)
                quadTo(236f, 760f, 218f, 742f)
                quadTo(200f, 724f, 200f, 700f)
                lineTo(200f, 140f)
                quadTo(200f, 116f, 218f, 98f)
                quadTo(236f, 80f, 260f, 80f)
                lineTo(820f, 80f)
                quadTo(844f, 80f, 862f, 98f)
                quadTo(880f, 116f, 880f, 140f)
                lineTo(880f, 700f)
                quadTo(880f, 724f, 862f, 742f)
                quadTo(844f, 760f, 820f, 760f)
                lineTo(260f, 760f)
                close()
                moveTo(140f, 880f)
                quadTo(116f, 880f, 98f, 862f)
                quadTo(80f, 844f, 80f, 820f)
                lineTo(80f, 230f)
                quadTo(80f, 217f, 88.5f, 208.5f)
                quadTo(97f, 200f, 110f, 200f)
                quadTo(123f, 200f, 131.5f, 208.5f)
                quadTo(140f, 217f, 140f, 230f)
                lineTo(140f, 820f)
                lineTo(730f, 820f)
                quadTo(743f, 820f, 751.5f, 828.5f)
                quadTo(760f, 837f, 760f, 850f)
                quadTo(760f, 863f, 751.5f, 871.5f)
                quadTo(743f, 880f, 730f, 880f)
                lineTo(140f, 880f)
                close()
            }
        }.build()
        return _TypeSpecimen!!
    }

@Suppress("ObjectPropertyName")
private var _TypeSpecimen: ImageVector? = null
