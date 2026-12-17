package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SaveClock: ImageVector
    get() {
        if (_SaveClock != null) {
            return _SaveClock!!
        }
        _SaveClock = ImageVector.Builder(
            name = "SaveClock",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(597.5f, 824.5f)
                quadTo(542f, 769f, 542f, 691f)
                quadTo(542f, 613f, 597.5f, 557.5f)
                quadTo(653f, 502f, 731f, 502f)
                quadTo(809f, 502f, 864.5f, 557.5f)
                quadTo(920f, 613f, 920f, 691f)
                quadTo(920f, 769f, 864.5f, 824.5f)
                quadTo(809f, 880f, 731f, 880f)
                quadTo(653f, 880f, 597.5f, 824.5f)
                close()
                moveTo(789f, 792f)
                lineTo(817f, 764f)
                lineTo(742f, 689f)
                lineTo(742f, 577f)
                lineTo(703f, 577f)
                lineTo(703f, 703f)
                lineTo(789f, 792f)
                close()
                moveTo(233f, 376f)
                lineTo(591f, 376f)
                lineTo(591f, 233f)
                lineTo(233f, 233f)
                lineTo(233f, 376f)
                close()
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 160f)
                quadTo(120f, 136f, 138f, 118f)
                quadTo(156f, 100f, 180f, 100f)
                lineTo(683f, 100f)
                lineTo(840f, 257f)
                lineTo(840f, 467f)
                quadTo(814f, 455f, 787.5f, 448.5f)
                quadTo(761f, 442f, 732f, 442f)
                quadTo(675f, 442f, 626.5f, 465.5f)
                quadTo(578f, 489f, 543f, 529f)
                quadTo(529f, 519f, 513.5f, 513f)
                quadTo(498f, 507f, 480f, 507f)
                quadTo(437f, 507f, 406.5f, 537.5f)
                quadTo(376f, 568f, 376f, 611f)
                quadTo(376f, 654f, 406.5f, 684.5f)
                quadTo(437f, 715f, 480f, 715f)
                lineTo(484f, 715f)
                quadTo(487f, 749f, 499.5f, 781.5f)
                quadTo(512f, 814f, 532f, 840f)
                lineTo(180f, 840f)
                close()
            }
        }.build()
        return _SaveClock!!
    }

@Suppress("ObjectPropertyName")
private var _SaveClock: ImageVector? = null
