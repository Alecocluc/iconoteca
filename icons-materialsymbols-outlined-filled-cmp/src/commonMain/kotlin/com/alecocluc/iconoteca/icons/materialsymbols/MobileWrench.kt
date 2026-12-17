package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MobileWrench: ImageVector
    get() {
        if (_MobileWrench != null) {
            return _MobileWrench!!
        }
        _MobileWrench = ImageVector.Builder(
            name = "MobileWrench",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(500f, 231f)
                quadTo(509f, 222f, 509f, 210f)
                quadTo(509f, 198f, 500f, 189f)
                quadTo(491f, 180f, 479f, 180f)
                quadTo(467f, 180f, 458f, 189f)
                quadTo(449f, 198f, 449f, 210f)
                quadTo(449f, 222f, 458f, 231f)
                quadTo(467f, 240f, 479f, 240f)
                quadTo(491f, 240f, 500f, 231f)
                close()
                moveTo(260f, 920f)
                quadTo(235f, 920f, 217.5f, 902.5f)
                quadTo(200f, 885f, 200f, 860f)
                lineTo(200f, 100f)
                quadTo(200f, 76f, 218f, 58f)
                quadTo(236f, 40f, 260f, 40f)
                lineTo(698f, 40f)
                quadTo(723f, 40f, 740.5f, 57.5f)
                quadTo(758f, 75f, 758f, 100f)
                lineTo(758f, 250f)
                quadTo(776f, 253f, 788f, 267f)
                quadTo(800f, 281f, 800f, 299f)
                lineTo(800f, 373f)
                quadTo(800f, 392f, 788f, 406f)
                quadTo(776f, 420f, 758f, 423f)
                lineTo(758f, 552f)
                quadTo(736f, 539f, 711.5f, 532f)
                quadTo(687f, 525f, 660f, 525f)
                quadTo(581f, 525f, 525.5f, 580f)
                quadTo(470f, 635f, 470f, 714f)
                quadTo(470f, 793f, 525.5f, 848.5f)
                quadTo(581f, 904f, 660f, 904f)
                lineTo(698f, 920f)
                lineTo(260f, 920f)
                close()
                moveTo(795f, 920f)
                lineTo(709f, 835f)
                quadTo(698f, 840f, 685.5f, 842.5f)
                quadTo(673f, 845f, 660f, 845f)
                quadTo(606f, 845f, 568f, 807f)
                quadTo(530f, 769f, 530f, 715f)
                quadTo(530f, 696f, 535f, 678.5f)
                quadTo(540f, 661f, 549f, 647f)
                lineTo(632f, 729f)
                lineTo(674f, 687f)
                lineTo(591f, 604f)
                quadTo(606f, 595f, 623.5f, 590f)
                quadTo(641f, 585f, 660f, 585f)
                quadTo(714f, 585f, 752f, 623f)
                quadTo(790f, 661f, 790f, 715f)
                quadTo(790f, 728f, 787.5f, 740.5f)
                quadTo(785f, 753f, 780f, 764f)
                lineTo(865f, 850f)
                lineTo(795f, 920f)
                close()
            }
        }.build()
        return _MobileWrench!!
    }

@Suppress("ObjectPropertyName")
private var _MobileWrench: ImageVector? = null
