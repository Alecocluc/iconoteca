package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.WaterLoss: ImageVector
    get() {
        if (_WaterLoss != null) {
            return _WaterLoss!!
        }
        _WaterLoss = ImageVector.Builder(
            name = "WaterLoss",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(444f, 630f)
                quadTo(392f, 630f, 342f, 644.5f)
                quadTo(292f, 659f, 247f, 685f)
                lineTo(262f, 820f)
                lineTo(698f, 820f)
                lineTo(715f, 670f)
                lineTo(697f, 670f)
                quadTo(660f, 670f, 629f, 664.5f)
                quadTo(598f, 659f, 544f, 644f)
                quadTo(519f, 637f, 494.5f, 633.5f)
                quadTo(470f, 630f, 444f, 630f)
                close()
                moveTo(240f, 620f)
                quadTo(287f, 596f, 338.96f, 583f)
                quadTo(390.93f, 570f, 444f, 570f)
                quadTo(474f, 570f, 503.5f, 574f)
                quadTo(533f, 578f, 560f, 586f)
                quadTo(611.13f, 600f, 638.23f, 605f)
                quadTo(665.32f, 610f, 696f, 610f)
                lineTo(721f, 610f)
                lineTo(773f, 140f)
                lineTo(187f, 140f)
                lineTo(240f, 620f)
                close()
                moveTo(262f, 880f)
                quadTo(239f, 880f, 221.66f, 865.07f)
                quadTo(204.31f, 850.14f, 202f, 827f)
                lineTo(128f, 154f)
                quadTo(125f, 124f, 145.11f, 102f)
                quadTo(165.21f, 80f, 195f, 80f)
                lineTo(765f, 80f)
                quadTo(794.79f, 80f, 814.89f, 102f)
                quadTo(835f, 124f, 832f, 154f)
                lineTo(758f, 827f)
                quadTo(755.69f, 850.14f, 738.34f, 865.07f)
                quadTo(721f, 880f, 698f, 880f)
                lineTo(262f, 880f)
                close()
                moveTo(444f, 820f)
                lineTo(698f, 820f)
                lineTo(262f, 820f)
                lineTo(444f, 820f)
                close()
            }
        }.build()
        return _WaterLoss!!
    }

@Suppress("ObjectPropertyName")
private var _WaterLoss: ImageVector? = null
