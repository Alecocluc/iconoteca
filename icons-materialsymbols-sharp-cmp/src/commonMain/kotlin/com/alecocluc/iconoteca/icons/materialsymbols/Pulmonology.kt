package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Pulmonology: ImageVector
    get() {
        if (_Pulmonology != null) {
            return _Pulmonology!!
        }
        _Pulmonology = ImageVector.Builder(
            name = "Pulmonology",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(440f, 840f)
                lineTo(80f, 840f)
                lineTo(80f, 545f)
                lineTo(212f, 200f)
                lineTo(390f, 200f)
                lineTo(390f, 340f)
                lineTo(330f, 340f)
                lineTo(330f, 260f)
                lineTo(254f, 260f)
                lineTo(140f, 556f)
                lineTo(140f, 780f)
                lineTo(380f, 780f)
                lineTo(380f, 660f)
                lineTo(440f, 660f)
                lineTo(440f, 840f)
                close()
                moveTo(879f, 840f)
                lineTo(519f, 840f)
                lineTo(519f, 660f)
                lineTo(579f, 660f)
                lineTo(579f, 780f)
                lineTo(819f, 780f)
                lineTo(819f, 556f)
                lineTo(704f, 260f)
                lineTo(630f, 260f)
                lineTo(630f, 340f)
                lineTo(570f, 340f)
                lineTo(570f, 200f)
                lineTo(746f, 200f)
                lineTo(879f, 545f)
                lineTo(879f, 840f)
                close()
                moveTo(355f, 525f)
                close()
                moveTo(604f, 525f)
                close()
                moveTo(480f, 443f)
                lineTo(376f, 546f)
                lineTo(334f, 504f)
                lineTo(450f, 388f)
                lineTo(450f, 80f)
                lineTo(510f, 80f)
                lineTo(510f, 388f)
                lineTo(625f, 504f)
                lineTo(583f, 546f)
                lineTo(480f, 443f)
                close()
            }
        }.build()
        return _Pulmonology!!
    }

@Suppress("ObjectPropertyName")
private var _Pulmonology: ImageVector? = null
