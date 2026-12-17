package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Pulmonology: ImageVector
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
                moveTo(450f, 80f)
                lineTo(510f, 80f)
                lineTo(510f, 388f)
                lineTo(626f, 504f)
                lineTo(680f, 450f)
                lineTo(570f, 340f)
                lineTo(570f, 200f)
                lineTo(746f, 200f)
                lineTo(880f, 545f)
                lineTo(880f, 840f)
                lineTo(520f, 840f)
                lineTo(520f, 660f)
                lineTo(542f, 504f)
                lineTo(480f, 442f)
                lineTo(418f, 504f)
                lineTo(440f, 660f)
                lineTo(440f, 840f)
                lineTo(80f, 840f)
                lineTo(80f, 545f)
                lineTo(214f, 200f)
                lineTo(390f, 200f)
                lineTo(390f, 340f)
                lineTo(280f, 450f)
                lineTo(334f, 504f)
                lineTo(450f, 388f)
                lineTo(450f, 80f)
                close()
            }
        }.build()
        return _Pulmonology!!
    }

@Suppress("ObjectPropertyName")
private var _Pulmonology: ImageVector? = null
