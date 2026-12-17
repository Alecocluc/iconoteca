package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MobileArrowRight: ImageVector
    get() {
        if (_MobileArrowRight != null) {
            return _MobileArrowRight!!
        }
        _MobileArrowRight = ImageVector.Builder(
            name = "MobileArrowRight",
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
                moveTo(310f, 450f)
                lineTo(310f, 510f)
                lineTo(537f, 510f)
                lineTo(463f, 584f)
                lineTo(505f, 626f)
                lineTo(651f, 480f)
                lineTo(505f, 334f)
                lineTo(463f, 376f)
                lineTo(537f, 450f)
                lineTo(310f, 450f)
                close()
            }
        }.build()
        return _MobileArrowRight!!
    }

@Suppress("ObjectPropertyName")
private var _MobileArrowRight: ImageVector? = null
