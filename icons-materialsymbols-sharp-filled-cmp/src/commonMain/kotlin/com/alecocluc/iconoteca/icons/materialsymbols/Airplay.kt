package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.Airplay: ImageVector
    get() {
        if (_Airplay != null) {
            return _Airplay!!
        }
        _Airplay = ImageVector.Builder(
            name = "Airplay",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(274f, 840f)
                lineTo(480f, 634f)
                lineTo(686f, 840f)
                lineTo(274f, 840f)
                close()
                moveTo(80f, 760f)
                lineTo(80f, 120f)
                lineTo(880f, 120f)
                lineTo(880f, 760f)
                lineTo(696f, 764f)
                lineTo(475f, 544f)
                lineTo(259f, 760f)
                lineTo(80f, 760f)
                close()
            }
        }.build()
        return _Airplay!!
    }

@Suppress("ObjectPropertyName")
private var _Airplay: ImageVector? = null
