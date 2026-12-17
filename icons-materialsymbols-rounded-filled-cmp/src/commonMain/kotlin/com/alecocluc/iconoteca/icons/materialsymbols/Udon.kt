package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Udon: ImageVector
    get() {
        if (_Udon != null) {
            return _Udon!!
        }
        _Udon = ImageVector.Builder(
            name = "Udon",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(210f, 480f)
                lineTo(260f, 480f)
                lineTo(260f, 319f)
                lineTo(210f, 319f)
                lineTo(210f, 480f)
                close()
                moveTo(210f, 269f)
                lineTo(260f, 269f)
                lineTo(260f, 198f)
                lineTo(210f, 204f)
                lineTo(210f, 269f)
                close()
                moveTo(310f, 480f)
                lineTo(360f, 480f)
                lineTo(360f, 319f)
                lineTo(310f, 319f)
                lineTo(310f, 480f)
                close()
                moveTo(310f, 269f)
                lineTo(360f, 269f)
                lineTo(360f, 187f)
                lineTo(310f, 193f)
                lineTo(310f, 269f)
                close()
                moveTo(102f, 610f)
                quadTo(94f, 587f, 89f, 564f)
                quadTo(84f, 541f, 82f, 516f)
                quadTo(80f, 502f, 90f, 491f)
                quadTo(100f, 480f, 115f, 480f)
                lineTo(160f, 480f)
                lineTo(160f, 187f)
                quadTo(160f, 176f, 168f, 167.5f)
                quadTo(176f, 159f, 187f, 157f)
                lineTo(853f, 83f)
                quadTo(864f, 81f, 872f, 89f)
                quadTo(880f, 97f, 880f, 108f)
                quadTo(880f, 118f, 874f, 124.5f)
                quadTo(868f, 131f, 858f, 132f)
                lineTo(410f, 182f)
                lineTo(410f, 269f)
                lineTo(855f, 269f)
                quadTo(866f, 269f, 873f, 276f)
                quadTo(880f, 283f, 880f, 294f)
                quadTo(880f, 305f, 873f, 312f)
                quadTo(866f, 319f, 855f, 319f)
                lineTo(410f, 319f)
                lineTo(410f, 480f)
                lineTo(845f, 480f)
                quadTo(859f, 480f, 869f, 491f)
                quadTo(879f, 502f, 878f, 516f)
                quadTo(876f, 541f, 871f, 564f)
                quadTo(866f, 587f, 858f, 610f)
                lineTo(102f, 610f)
                close()
                moveTo(480f, 880f)
                quadTo(365f, 880f, 272f, 822f)
                quadTo(179f, 764f, 128f, 670f)
                lineTo(832f, 670f)
                quadTo(781f, 764f, 688f, 822f)
                quadTo(595f, 880f, 480f, 880f)
                close()
            }
        }.build()
        return _Udon!!
    }

@Suppress("ObjectPropertyName")
private var _Udon: ImageVector? = null
