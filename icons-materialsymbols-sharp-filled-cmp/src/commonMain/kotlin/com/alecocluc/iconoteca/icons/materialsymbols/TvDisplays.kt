package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.TvDisplays: ImageVector
    get() {
        if (_TvDisplays != null) {
            return _TvDisplays!!
        }
        _TvDisplays = ImageVector.Builder(
            name = "TvDisplays",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 633f)
                lineTo(80f, 80f)
                lineTo(714f, 80f)
                lineTo(714f, 140f)
                lineTo(140f, 140f)
                lineTo(140f, 633f)
                lineTo(80f, 633f)
                close()
                moveTo(448f, 880f)
                lineTo(448f, 800f)
                lineTo(240f, 800f)
                lineTo(240f, 240f)
                lineTo(920f, 240f)
                lineTo(920f, 800f)
                lineTo(712f, 800f)
                lineTo(712f, 880f)
                lineTo(448f, 880f)
                close()
            }
        }.build()
        return _TvDisplays!!
    }

@Suppress("ObjectPropertyName")
private var _TvDisplays: ImageVector? = null
