package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Vignette: ImageVector
    get() {
        if (_Vignette != null) {
            return _Vignette!!
        }
        _Vignette = ImageVector.Builder(
            name = "Vignette",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 800f)
                quadTo(116f, 800f, 98f, 782f)
                quadTo(80f, 764f, 80f, 740f)
                lineTo(80f, 220f)
                quadTo(80f, 196f, 98f, 178f)
                quadTo(116f, 160f, 140f, 160f)
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 740f)
                quadTo(880f, 764f, 862f, 782f)
                quadTo(844f, 800f, 820f, 800f)
                lineTo(140f, 800f)
                close()
                moveTo(140f, 740f)
                lineTo(820f, 740f)
                lineTo(820f, 220f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(140f, 740f)
                lineTo(140f, 220f)
                lineTo(140f, 740f)
                close()
                moveTo(652.82f, 593.5f)
                quadTo(725f, 546f, 725f, 480f)
                quadTo(725f, 414f, 652.82f, 366.5f)
                quadTo(580.63f, 319f, 481f, 319f)
                quadTo(381.37f, 319f, 309.18f, 366.5f)
                quadTo(237f, 414f, 237f, 480f)
                quadTo(237f, 546f, 309.18f, 593.5f)
                quadTo(381.37f, 641f, 481f, 641f)
                quadTo(580.63f, 641f, 652.82f, 593.5f)
                close()
                moveTo(351.5f, 551.5f)
                quadTo(297f, 522f, 297f, 480f)
                quadTo(297f, 438f, 351.68f, 408.5f)
                quadTo(406.36f, 379f, 481.18f, 379f)
                quadTo(556f, 379f, 610.5f, 408.5f)
                quadTo(665f, 438f, 665f, 480f)
                quadTo(665f, 522f, 610.32f, 551.5f)
                quadTo(555.64f, 581f, 480.82f, 581f)
                quadTo(406f, 581f, 351.5f, 551.5f)
                close()
            }
        }.build()
        return _Vignette!!
    }

@Suppress("ObjectPropertyName")
private var _Vignette: ImageVector? = null
