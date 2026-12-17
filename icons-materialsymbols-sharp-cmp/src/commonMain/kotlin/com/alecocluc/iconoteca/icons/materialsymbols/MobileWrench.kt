package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.MobileWrench: ImageVector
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
                moveTo(200f, 920f)
                lineTo(200f, 40f)
                lineTo(758f, 40f)
                lineTo(758f, 250f)
                lineTo(800f, 250f)
                lineTo(800f, 423f)
                lineTo(758f, 423f)
                lineTo(758f, 530f)
                lineTo(698f, 530f)
                lineTo(698f, 100f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                lineTo(539f, 860f)
                lineTo(539f, 920f)
                lineTo(200f, 920f)
                close()
                moveTo(795f, 920f)
                lineTo(708.78f, 835f)
                quadTo(698f, 840f, 685.33f, 842.5f)
                quadTo(672.67f, 845f, 660f, 845f)
                quadTo(606f, 845f, 568f, 807.12f)
                quadTo(530f, 769.24f, 530f, 715f)
                quadTo(530f, 696.31f, 535f, 678.65f)
                quadTo(540f, 661f, 549f, 647f)
                lineTo(632f, 729f)
                lineTo(674f, 687f)
                lineTo(591f, 604f)
                quadTo(606.45f, 595.06f, 623.96f, 590.03f)
                quadTo(641.46f, 585f, 660f, 585f)
                quadTo(713.86f, 585f, 751.93f, 623f)
                quadTo(790f, 661f, 790f, 715f)
                quadTo(790f, 727.67f, 787.5f, 740.33f)
                quadTo(785f, 753f, 780f, 763.78f)
                lineTo(865f, 850f)
                lineTo(795f, 920f)
                close()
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
                moveTo(260f, 860f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                close()
            }
        }.build()
        return _MobileWrench!!
    }

@Suppress("ObjectPropertyName")
private var _MobileWrench: ImageVector? = null
