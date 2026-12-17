package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.LightningStand: ImageVector
    get() {
        if (_LightningStand != null) {
            return _LightningStand!!
        }
        _LightningStand = ImageVector.Builder(
            name = "LightningStand",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(270.5f, 845.5f)
                quadTo(200f, 811f, 200f, 742f)
                quadTo(200f, 710f, 215f, 691f)
                quadTo(230f, 672f, 261f, 654f)
                quadTo(250f, 662f, 245f, 673.5f)
                quadTo(240f, 685f, 240f, 701f)
                quadTo(240f, 735f, 262.5f, 754f)
                quadTo(285f, 773f, 320f, 782f)
                quadTo(355f, 791f, 397.5f, 792.5f)
                quadTo(440f, 794f, 480f, 794f)
                quadTo(520f, 794f, 562.5f, 792.5f)
                quadTo(605f, 791f, 640f, 782f)
                quadTo(675f, 773f, 697.5f, 754f)
                quadTo(720f, 735f, 720f, 701f)
                quadTo(720f, 685f, 715f, 673.5f)
                quadTo(710f, 662f, 699f, 654f)
                quadTo(730f, 672f, 745f, 691f)
                quadTo(760f, 710f, 760f, 742f)
                quadTo(760f, 811f, 689.5f, 845.5f)
                quadTo(619f, 880f, 480f, 880f)
                quadTo(341f, 880f, 270.5f, 845.5f)
                close()
                moveTo(323f, 747.5f)
                quadTo(271f, 731f, 271f, 699f)
                quadTo(271f, 666f, 322f, 650f)
                quadTo(373f, 634f, 480f, 634f)
                quadTo(587f, 634f, 637.5f, 651f)
                quadTo(688f, 668f, 688f, 699f)
                quadTo(688f, 731f, 636.5f, 747.5f)
                quadTo(585f, 764f, 480f, 764f)
                quadTo(375f, 764f, 323f, 747.5f)
                close()
                moveTo(443f, 549f)
                lineTo(443f, 352f)
                lineTo(366f, 352f)
                lineTo(517f, 78f)
                lineTo(517f, 275f)
                lineTo(594f, 275f)
                lineTo(443f, 549f)
                close()
            }
        }.build()
        return _LightningStand!!
    }

@Suppress("ObjectPropertyName")
private var _LightningStand: ImageVector? = null
