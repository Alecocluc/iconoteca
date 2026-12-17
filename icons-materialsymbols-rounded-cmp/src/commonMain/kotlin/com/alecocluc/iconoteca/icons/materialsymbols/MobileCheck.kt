package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.MobileCheck: ImageVector
    get() {
        if (_MobileCheck != null) {
            return _MobileCheck!!
        }
        _MobileCheck = ImageVector.Builder(
            name = "MobileCheck",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(260f, 920f)
                quadTo(235.25f, 920f, 217.63f, 902.37f)
                quadTo(200f, 884.75f, 200f, 860f)
                lineTo(200f, 100f)
                quadTo(200f, 76f, 218f, 58f)
                quadTo(236f, 40f, 260f, 40f)
                lineTo(698f, 40f)
                quadTo(722.75f, 40f, 740.38f, 57.62f)
                quadTo(758f, 75.25f, 758f, 100f)
                lineTo(758f, 250f)
                quadTo(776f, 253f, 788f, 266.95f)
                quadTo(800f, 280.91f, 800f, 298.58f)
                lineTo(800f, 373f)
                quadTo(800f, 392f, 788f, 406f)
                quadTo(776f, 420f, 758f, 423f)
                lineTo(758f, 860f)
                quadTo(758f, 884.75f, 740.38f, 902.37f)
                quadTo(722.75f, 920f, 698f, 920f)
                lineTo(260f, 920f)
                close()
                moveTo(260f, 860f)
                lineTo(698f, 860f)
                lineTo(698f, 100f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                close()
                moveTo(260f, 860f)
                lineTo(260f, 100f)
                lineTo(260f, 860f)
                close()
                moveTo(442f, 516f)
                lineTo(393f, 467f)
                quadTo(384f, 458f, 372f, 458f)
                quadTo(360f, 458f, 351f, 467f)
                quadTo(342f, 476f, 342f, 488f)
                quadTo(342f, 500f, 351f, 509f)
                lineTo(421f, 579f)
                quadTo(430f, 588f, 442f, 588f)
                quadTo(454f, 588f, 463f, 579f)
                lineTo(619f, 423f)
                quadTo(628f, 414f, 628f, 402f)
                quadTo(628f, 390f, 619f, 381f)
                quadTo(610f, 372f, 598f, 372f)
                quadTo(586f, 372f, 577f, 381f)
                lineTo(442f, 516f)
                close()
            }
        }.build()
        return _MobileCheck!!
    }

@Suppress("ObjectPropertyName")
private var _MobileCheck: ImageVector? = null
