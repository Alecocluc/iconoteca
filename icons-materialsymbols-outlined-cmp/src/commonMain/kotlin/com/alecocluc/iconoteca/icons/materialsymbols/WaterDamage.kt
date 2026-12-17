package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.WaterDamage: ImageVector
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
                moveTo(201f, 800f)
                lineTo(201f, 408f)
                lineTo(76f, 504f)
                lineTo(40f, 456f)
                lineTo(480f, 119f)
                lineTo(920f, 456f)
                lineTo(884f, 504f)
                lineTo(759f, 408f)
                lineTo(759f, 800f)
                lineTo(201f, 800f)
                close()
                moveTo(529.5f, 609.5f)
                quadTo(550f, 589f, 550f, 560f)
                quadTo(550f, 534f, 540f, 514f)
                quadTo(530f, 494f, 480f, 422f)
                quadTo(430f, 494f, 420f, 514f)
                quadTo(410f, 534f, 410f, 560f)
                quadTo(410f, 589f, 430.5f, 609.5f)
                quadTo(451f, 630f, 480f, 630f)
                quadTo(509f, 630f, 529.5f, 609.5f)
                close()
                moveTo(480f, 560f)
                close()
            }
        }.build()
        return _WaterDamage!!
    }

@Suppress("ObjectPropertyName")
private var _WaterDamage: ImageVector? = null
