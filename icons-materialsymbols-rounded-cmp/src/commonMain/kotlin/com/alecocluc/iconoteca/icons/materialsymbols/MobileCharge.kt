package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.MobileCharge: ImageVector
    get() {
        if (_MobileCharge != null) {
            return _MobileCharge!!
        }
        _MobileCharge = ImageVector.Builder(
            name = "MobileCharge",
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
                moveTo(460f, 520f)
                lineTo(460f, 658f)
                quadTo(460f, 664f, 466f, 665.5f)
                quadTo(472f, 667f, 474f, 662f)
                lineTo(569f, 462f)
                quadTo(573f, 454f, 568.57f, 447f)
                quadTo(564.13f, 440f, 556f, 440f)
                lineTo(500f, 440f)
                lineTo(500f, 302f)
                quadTo(500f, 296f, 494f, 294.5f)
                quadTo(488f, 293f, 486f, 298f)
                lineTo(391f, 498f)
                quadTo(387f, 506f, 391.43f, 513f)
                quadTo(395.87f, 520f, 404f, 520f)
                lineTo(460f, 520f)
                close()
            }
        }.build()
        return _MobileCharge!!
    }

@Suppress("ObjectPropertyName")
private var _MobileCharge: ImageVector? = null
