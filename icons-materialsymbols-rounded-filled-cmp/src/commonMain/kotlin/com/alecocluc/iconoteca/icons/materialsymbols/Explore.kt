package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Explore: ImageVector
    get() {
        if (_Explore != null) {
            return _Explore!!
        }
        _Explore = ImageVector.Builder(
            name = "Explore",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(330f, 649f)
                lineTo(543f, 583f)
                quadTo(557f, 578f, 567f, 568f)
                quadTo(577f, 558f, 582f, 544f)
                lineTo(648f, 331f)
                quadTo(651f, 322f, 644.5f, 315.5f)
                quadTo(638f, 309f, 629f, 312f)
                lineTo(416f, 378f)
                quadTo(402f, 383f, 392f, 393f)
                quadTo(382f, 403f, 377f, 417f)
                lineTo(311f, 630f)
                quadTo(308f, 639f, 314.5f, 645.5f)
                quadTo(321f, 652f, 330f, 649f)
                close()
                moveTo(480f, 520f)
                quadTo(463f, 520f, 451.5f, 508.5f)
                quadTo(440f, 497f, 440f, 480f)
                quadTo(440f, 463f, 451.5f, 451.5f)
                quadTo(463f, 440f, 480f, 440f)
                quadTo(497f, 440f, 508.5f, 451.5f)
                quadTo(520f, 463f, 520f, 480f)
                quadTo(520f, 497f, 508.5f, 508.5f)
                quadTo(497f, 520f, 480f, 520f)
                close()
                moveTo(480f, 880f)
                quadTo(398f, 880f, 325f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635f)
                quadTo(80f, 562f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197.5f, 197f)
                quadTo(252f, 143f, 325f, 111.5f)
                quadTo(398f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 562f, 848.5f, 635f)
                quadTo(817f, 708f, 763f, 762.5f)
                quadTo(709f, 817f, 636f, 848.5f)
                quadTo(563f, 880f, 480f, 880f)
                close()
            }
        }.build()
        return _Explore!!
    }

@Suppress("ObjectPropertyName")
private var _Explore: ImageVector? = null
