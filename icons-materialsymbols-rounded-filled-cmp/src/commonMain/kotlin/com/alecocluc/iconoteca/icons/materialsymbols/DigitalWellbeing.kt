package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.DigitalWellbeing: ImageVector
    get() {
        if (_DigitalWellbeing != null) {
            return _DigitalWellbeing!!
        }
        _DigitalWellbeing = ImageVector.Builder(
            name = "DigitalWellbeing",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(385f, 309f)
                quadTo(346f, 270f, 346f, 214f)
                quadTo(346f, 158f, 385f, 119f)
                quadTo(424f, 80f, 480f, 80f)
                quadTo(536f, 80f, 575f, 119f)
                quadTo(614f, 158f, 614f, 214f)
                quadTo(614f, 270f, 575f, 309f)
                quadTo(536f, 348f, 480f, 348f)
                quadTo(424f, 348f, 385f, 309f)
                close()
                moveTo(438f, 838f)
                lineTo(240f, 640f)
                quadTo(222f, 622f, 211f, 595.5f)
                quadTo(200f, 569f, 200f, 534f)
                quadTo(200f, 478f, 239.5f, 438.5f)
                quadTo(279f, 399f, 335f, 399f)
                quadTo(361f, 399f, 383.5f, 411f)
                quadTo(406f, 423f, 423f, 440f)
                lineTo(480f, 497f)
                lineTo(537f, 440f)
                quadTo(554f, 423f, 576.5f, 411f)
                quadTo(599f, 399f, 625f, 399f)
                quadTo(681f, 399f, 720.5f, 438.5f)
                quadTo(760f, 478f, 760f, 534f)
                quadTo(760f, 569f, 749f, 595.5f)
                quadTo(738f, 622f, 720f, 640f)
                lineTo(522f, 838f)
                quadTo(513f, 847f, 502f, 851f)
                quadTo(491f, 855f, 480f, 855f)
                quadTo(469f, 855f, 458f, 851f)
                quadTo(447f, 847f, 438f, 838f)
                close()
            }
        }.build()
        return _DigitalWellbeing!!
    }

@Suppress("ObjectPropertyName")
private var _DigitalWellbeing: ImageVector? = null
