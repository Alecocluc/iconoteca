package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.WaterDamage: ImageVector
    get() {
        if (_WaterDamage != null) {
            return _WaterDamage!!
        }
        _WaterDamage = ImageVector.Builder(
            name = "WaterDamage",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(261f, 800f)
                quadTo(236f, 800f, 218.5f, 782.5f)
                quadTo(201f, 765f, 201f, 740f)
                lineTo(201f, 408f)
                lineTo(100f, 486f)
                quadTo(90f, 494f, 78f, 492f)
                quadTo(66f, 490f, 58f, 480f)
                quadTo(50f, 470f, 52f, 458f)
                quadTo(54f, 446f, 64f, 438f)
                lineTo(444f, 147f)
                quadTo(461f, 135f, 480f, 135f)
                quadTo(499f, 135f, 516f, 147f)
                lineTo(897f, 438f)
                quadTo(907f, 446f, 908.5f, 458f)
                quadTo(910f, 470f, 902f, 480f)
                quadTo(894f, 490f, 882f, 492f)
                quadTo(870f, 494f, 860f, 486f)
                lineTo(759f, 408f)
                lineTo(759f, 740f)
                quadTo(759f, 765f, 741.5f, 782.5f)
                quadTo(724f, 800f, 699f, 800f)
                lineTo(261f, 800f)
                close()
                moveTo(529.5f, 609.5f)
                quadTo(550f, 589f, 550f, 560f)
                quadTo(550f, 534f, 539.5f, 513f)
                quadTo(529f, 492f, 480f, 422f)
                quadTo(431f, 492f, 420.5f, 513f)
                quadTo(410f, 534f, 410f, 560f)
                quadTo(410f, 589f, 430.5f, 609.5f)
                quadTo(451f, 630f, 480f, 630f)
                quadTo(509f, 630f, 529.5f, 609.5f)
                close()
            }
        }.build()
        return _WaterDamage!!
    }

@Suppress("ObjectPropertyName")
private var _WaterDamage: ImageVector? = null
