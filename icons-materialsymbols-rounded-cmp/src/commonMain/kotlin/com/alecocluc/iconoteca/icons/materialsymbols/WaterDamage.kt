package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.WaterDamage: ImageVector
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
                moveTo(261f, 740f)
                lineTo(699f, 740f)
                lineTo(699f, 363f)
                lineTo(480f, 195f)
                lineTo(261f, 363f)
                lineTo(261f, 740f)
                close()
                moveTo(261f, 800f)
                quadTo(236.25f, 800f, 218.63f, 782.37f)
                quadTo(201f, 764.75f, 201f, 740f)
                lineTo(201f, 408f)
                lineTo(100f, 486f)
                quadTo(90.39f, 494f, 78.2f, 492f)
                quadTo(66f, 490f, 58f, 479.63f)
                quadTo(50f, 470f, 51.94f, 457.81f)
                quadTo(53.89f, 445.62f, 64f, 438f)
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
                quadTo(759f, 764.75f, 741.38f, 782.37f)
                quadTo(723.75f, 800f, 699f, 800f)
                lineTo(261f, 800f)
                close()
                moveTo(529.5f, 609.44f)
                quadTo(550f, 588.87f, 550f, 560f)
                quadTo(550f, 534f, 540f, 514f)
                quadTo(530f, 494f, 480f, 422f)
                quadTo(430f, 494f, 420f, 514f)
                quadTo(410f, 534f, 410f, 560f)
                quadTo(410f, 588.87f, 430.59f, 609.44f)
                quadTo(451.18f, 630f, 480.09f, 630f)
                quadTo(509f, 630f, 529.5f, 609.44f)
                close()
                moveTo(480f, 560f)
                close()
            }
        }.build()
        return _WaterDamage!!
    }

@Suppress("ObjectPropertyName")
private var _WaterDamage: ImageVector? = null
