package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.SaveClock: ImageVector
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
                moveTo(180f, 780f)
                lineTo(180f, 160f)
                lineTo(180f, 447f)
                lineTo(180f, 442f)
                lineTo(180f, 780f)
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
                quadTo(825.83f, 459.71f, 810.92f, 454.86f)
                quadTo(796f, 450f, 780f, 447f)
                lineTo(780f, 284f)
                lineTo(656f, 160f)
                lineTo(180f, 160f)
                lineTo(180f, 780f)
                lineTo(499f, 780f)
                quadTo(505f, 797f, 513f, 811.5f)
                quadTo(521f, 826f, 532f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(484f, 715f)
                quadTo(483f, 709f, 483f, 703.12f)
                lineTo(483f, 691f)
                quadTo(483f, 646.12f, 498.5f, 604.56f)
                quadTo(514f, 563f, 543f, 529f)
                quadTo(529f, 519f, 512.95f, 513f)
                quadTo(496.9f, 507f, 480f, 507f)
                quadTo(436.67f, 507f, 406.33f, 537.33f)
                quadTo(376f, 567.67f, 376f, 611f)
                quadTo(376f, 655f, 407.5f, 685f)
                quadTo(439f, 715f, 484f, 715f)
                close()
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
                moveTo(742f, 689f)
                lineTo(742f, 577f)
                lineTo(703f, 577f)
                lineTo(703f, 703f)
                lineTo(789.24f, 792f)
                lineTo(817f, 764f)
                lineTo(742f, 689f)
                close()
                moveTo(233f, 376f)
                lineTo(591f, 376f)
                lineTo(591f, 233f)
                lineTo(233f, 233f)
                lineTo(233f, 376f)
                close()
            }
        }.build()
        return _SaveClock!!
    }

@Suppress("ObjectPropertyName")
private var _SaveClock: ImageVector? = null
