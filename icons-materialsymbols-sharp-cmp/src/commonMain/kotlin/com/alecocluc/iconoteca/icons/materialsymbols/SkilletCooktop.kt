package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.SkilletCooktop: ImageVector
    get() {
        if (_SkilletCooktop != null) {
            return _SkilletCooktop!!
        }
        _SkilletCooktop = ImageVector.Builder(
            name = "SkilletCooktop",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 590f)
                lineTo(120f, 320f)
                lineTo(660f, 320f)
                lineTo(660f, 246f)
                lineTo(910f, 161f)
                lineTo(929f, 218f)
                lineTo(720f, 288f)
                lineTo(720f, 590f)
                lineTo(120f, 590f)
                close()
                moveTo(180f, 530f)
                lineTo(660f, 530f)
                lineTo(660f, 380f)
                lineTo(180f, 380f)
                lineTo(180f, 530f)
                close()
                moveTo(390f, 840f)
                lineTo(390f, 710f)
                lineTo(80f, 710f)
                lineTo(80f, 650f)
                lineTo(450f, 650f)
                lineTo(450f, 840f)
                lineTo(390f, 840f)
                close()
                moveTo(510f, 840f)
                lineTo(510f, 650f)
                lineTo(880f, 650f)
                lineTo(880f, 710f)
                lineTo(570f, 710f)
                lineTo(570f, 840f)
                lineTo(510f, 840f)
                close()
                moveTo(420f, 455f)
                close()
            }
        }.build()
        return _SkilletCooktop!!
    }

@Suppress("ObjectPropertyName")
private var _SkilletCooktop: ImageVector? = null
