package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MobileArrowUpRight: ImageVector
    get() {
        if (_MobileArrowUpRight != null) {
            return _MobileArrowUpRight!!
        }
        _MobileArrowUpRight = ImageVector.Builder(
            name = "MobileArrowUpRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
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
                lineTo(758f, 860f)
                quadTo(758f, 885f, 740.5f, 902.5f)
                quadTo(723f, 920f, 698f, 920f)
                lineTo(260f, 920f)
                close()
                moveTo(385f, 618f)
                lineTo(540f, 463f)
                lineTo(540f, 576f)
                lineTo(600f, 576f)
                lineTo(600f, 360f)
                lineTo(384f, 360f)
                lineTo(384f, 420f)
                lineTo(498f, 420f)
                lineTo(343f, 575f)
                lineTo(385f, 618f)
                close()
            }
        }.build()
        return _MobileArrowUpRight!!
    }

@Suppress("ObjectPropertyName")
private var _MobileArrowUpRight: ImageVector? = null
