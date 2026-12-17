package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.FlightsAndHotels: ImageVector
    get() {
        if (_FlightsAndHotels != null) {
            return _FlightsAndHotels!!
        }
        _FlightsAndHotels = ImageVector.Builder(
            name = "FlightsAndHotels",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(296.5f, 602.5f)
                quadTo(318f, 581f, 350f, 581f)
                quadTo(382f, 581f, 403.5f, 602.5f)
                quadTo(425f, 624f, 425f, 656f)
                quadTo(425f, 688f, 403.5f, 709.5f)
                quadTo(382f, 731f, 350f, 731f)
                quadTo(318f, 731f, 296.5f, 709.5f)
                quadTo(275f, 688f, 275f, 656f)
                quadTo(275f, 624f, 296.5f, 602.5f)
                close()
                moveTo(480f, 585f)
                lineTo(740f, 585f)
                quadTo(764f, 585f, 782f, 603f)
                quadTo(800f, 621f, 800f, 645f)
                lineTo(800f, 920f)
                lineTo(740f, 920f)
                lineTo(740f, 829f)
                lineTo(220f, 829f)
                lineTo(220f, 920f)
                lineTo(160f, 920f)
                lineTo(160f, 527f)
                lineTo(220f, 527f)
                lineTo(220f, 769f)
                lineTo(480f, 769f)
                lineTo(480f, 585f)
                close()
                moveTo(632f, 524f)
                lineTo(515f, 306f)
                lineTo(406f, 415f)
                lineTo(416f, 487f)
                lineTo(386f, 515f)
                lineTo(331f, 424f)
                lineTo(236f, 374f)
                lineTo(266f, 346f)
                lineTo(343f, 357f)
                lineTo(456f, 244f)
                lineTo(230f, 131f)
                lineTo(273f, 91f)
                lineTo(545f, 159f)
                lineTo(652f, 52f)
                quadTo(665f, 39f, 684f, 37.5f)
                quadTo(703f, 36f, 717f, 50f)
                quadTo(730f, 63f, 729f, 80.5f)
                quadTo(728f, 98f, 715f, 111f)
                lineTo(608f, 218f)
                lineTo(675f, 484f)
                lineTo(632f, 524f)
                close()
                moveTo(740f, 769f)
                lineTo(740f, 645f)
                lineTo(540f, 645f)
                lineTo(540f, 769f)
                lineTo(740f, 769f)
                close()
                moveTo(540f, 769f)
                lineTo(540f, 645f)
                lineTo(540f, 769f)
                close()
            }
        }.build()
        return _FlightsAndHotels!!
    }

@Suppress("ObjectPropertyName")
private var _FlightsAndHotels: ImageVector? = null
