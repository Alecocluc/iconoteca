package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.LightningStand: ImageVector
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
                moveTo(480f, 880f)
                quadTo(358f, 880f, 279f, 849f)
                quadTo(200f, 818f, 200f, 742f)
                quadTo(200f, 666f, 279f, 635f)
                quadTo(358f, 604f, 480f, 604f)
                quadTo(602f, 604f, 681f, 635f)
                quadTo(760f, 666f, 760f, 742f)
                quadTo(760f, 818f, 681f, 849f)
                quadTo(602f, 880f, 480f, 880f)
                close()
                moveTo(480f, 794f)
                quadTo(358f, 794f, 302f, 773f)
                quadTo(246f, 752f, 238f, 701f)
                quadTo(233f, 709f, 231.5f, 721f)
                quadTo(230f, 733f, 230f, 742f)
                quadTo(230f, 794f, 294.5f, 822f)
                quadTo(359f, 850f, 480f, 850f)
                quadTo(601f, 850f, 665.5f, 822f)
                quadTo(730f, 794f, 730f, 742f)
                quadTo(730f, 733f, 728.5f, 721f)
                quadTo(727f, 709f, 722f, 701f)
                quadTo(713f, 752f, 657.5f, 773f)
                quadTo(602f, 794f, 480f, 794f)
                close()
                moveTo(637f, 747.5f)
                quadTo(688f, 731f, 688f, 698f)
                quadTo(688f, 665f, 637f, 649.5f)
                quadTo(586f, 634f, 480f, 634f)
                quadTo(374f, 634f, 322.5f, 649.5f)
                quadTo(271f, 665f, 271f, 698f)
                quadTo(271f, 731f, 322.5f, 747.5f)
                quadTo(374f, 764f, 480f, 764f)
                quadTo(586f, 764f, 637f, 747.5f)
                close()
                moveTo(443f, 549f)
                lineTo(443f, 352f)
                lineTo(366f, 352f)
                lineTo(517f, 78f)
                lineTo(517f, 275f)
                lineTo(594f, 275f)
                lineTo(443f, 549f)
                close()
                moveTo(480f, 764f)
                close()
                moveTo(480f, 850f)
                close()
                moveTo(480f, 794f)
                close()
            }
        }.build()
        return _LightningStand!!
    }

@Suppress("ObjectPropertyName")
private var _LightningStand: ImageVector? = null
