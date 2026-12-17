package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Pulmonology: ImageVector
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
                moveTo(190f, 840f)
                quadTo(144f, 840f, 112f, 808f)
                quadTo(80f, 776f, 80f, 730f)
                lineTo(80f, 545f)
                lineTo(188f, 266f)
                quadTo(200f, 235f, 228f, 217.5f)
                quadTo(256f, 200f, 289f, 200f)
                quadTo(331f, 200f, 360.5f, 229.5f)
                quadTo(390f, 259f, 390f, 301f)
                lineTo(390f, 362f)
                lineTo(291f, 461f)
                lineTo(334f, 504f)
                lineTo(450f, 388f)
                lineTo(450f, 80f)
                lineTo(510f, 80f)
                lineTo(510f, 388f)
                lineTo(626f, 504f)
                lineTo(669f, 461f)
                lineTo(570f, 362f)
                lineTo(570f, 301f)
                quadTo(570f, 259f, 599.5f, 229.5f)
                quadTo(629f, 200f, 671f, 200f)
                quadTo(704f, 200f, 732f, 217.5f)
                quadTo(760f, 235f, 772f, 266f)
                lineTo(880f, 545f)
                lineTo(880f, 730f)
                quadTo(880f, 776f, 848f, 808f)
                quadTo(816f, 840f, 770f, 840f)
                lineTo(630f, 840f)
                quadTo(584f, 840f, 552f, 808f)
                quadTo(520f, 776f, 520f, 730f)
                lineTo(520f, 660f)
                lineTo(541f, 504f)
                lineTo(480f, 442f)
                lineTo(418f, 504f)
                lineTo(440f, 660f)
                lineTo(440f, 730f)
                quadTo(440f, 776f, 408f, 808f)
                quadTo(376f, 840f, 330f, 840f)
                lineTo(190f, 840f)
                close()
            }
        }.build()
        return _Pulmonology!!
    }

@Suppress("ObjectPropertyName")
private var _Pulmonology: ImageVector? = null
