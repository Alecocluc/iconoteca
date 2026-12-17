package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Udon: ImageVector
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
                lineTo(210f, 203.68f)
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
                moveTo(858f, 610f)
                lineTo(102f, 610f)
                quadTo(91f, 578.58f, 85.5f, 546.62f)
                quadTo(80f, 514.67f, 80f, 480f)
                lineTo(160f, 480f)
                lineTo(160f, 160f)
                lineTo(880f, 80f)
                lineTo(880f, 130f)
                lineTo(410f, 182f)
                lineTo(410f, 269f)
                lineTo(880f, 269f)
                lineTo(880f, 319f)
                lineTo(410f, 319f)
                lineTo(410f, 480f)
                lineTo(880f, 480f)
                quadTo(880f, 514.67f, 874.5f, 546.62f)
                quadTo(869f, 578.58f, 858f, 610f)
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
