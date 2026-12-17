package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.SheetsRtl: ImageVector
    get() {
        if (_SheetsRtl != null) {
            return _SheetsRtl!!
        }
        _SheetsRtl = ImageVector.Builder(
            name = "SheetsRtl",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(205f, 520f)
                quadTo(186.25f, 520f, 173.13f, 506.87f)
                quadTo(160f, 493.75f, 160f, 475f)
                lineTo(160f, 85f)
                quadTo(160f, 66.25f, 173.13f, 53.12f)
                quadTo(186.25f, 40f, 205f, 40f)
                lineTo(755f, 40f)
                quadTo(773.75f, 40f, 786.88f, 53.12f)
                quadTo(800f, 66.25f, 800f, 85f)
                lineTo(800f, 475f)
                quadTo(800f, 493.75f, 786.88f, 506.87f)
                quadTo(773.75f, 520f, 755f, 520f)
                lineTo(205f, 520f)
                close()
                moveTo(240f, 240f)
                lineTo(440f, 240f)
                lineTo(440f, 120f)
                lineTo(240f, 120f)
                lineTo(240f, 240f)
                close()
                moveTo(520f, 240f)
                lineTo(720f, 240f)
                lineTo(720f, 120f)
                lineTo(520f, 120f)
                lineTo(520f, 240f)
                close()
                moveTo(440f, 440f)
                lineTo(440f, 320f)
                lineTo(240f, 320f)
                lineTo(240f, 440f)
                lineTo(440f, 440f)
                close()
                moveTo(520f, 440f)
                lineTo(720f, 440f)
                lineTo(720f, 320f)
                lineTo(520f, 320f)
                lineTo(520f, 440f)
                close()
                moveTo(280f, 880f)
                lineTo(120f, 720f)
                lineTo(280f, 560f)
                lineTo(336f, 616f)
                lineTo(273f, 680f)
                lineTo(800f, 680f)
                lineTo(800f, 760f)
                lineTo(273f, 760f)
                lineTo(336f, 824f)
                lineTo(280f, 880f)
                close()
            }
        }.build()
        return _SheetsRtl!!
    }

@Suppress("ObjectPropertyName")
private var _SheetsRtl: ImageVector? = null
