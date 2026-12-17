package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Newsstand: ImageVector
    get() {
        if (_Newsstand != null) {
            return _Newsstand!!
        }
        _Newsstand = ImageVector.Builder(
            name = "Newsstand",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 800f)
                lineTo(80f, 740f)
                lineTo(880f, 740f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(169f, 640f)
                lineTo(169f, 324f)
                lineTo(229f, 324f)
                lineTo(229f, 640f)
                lineTo(169f, 640f)
                close()
                moveTo(328f, 640f)
                lineTo(328f, 160f)
                lineTo(388f, 160f)
                lineTo(388f, 640f)
                lineTo(328f, 640f)
                close()
                moveTo(487f, 640f)
                lineTo(487f, 160f)
                lineTo(547f, 160f)
                lineTo(547f, 640f)
                lineTo(487f, 640f)
                close()
                moveTo(762f, 640f)
                lineTo(597f, 360f)
                lineTo(651f, 330f)
                lineTo(813f, 610f)
                lineTo(762f, 640f)
                close()
            }
        }.build()
        return _Newsstand!!
    }

@Suppress("ObjectPropertyName")
private var _Newsstand: ImageVector? = null
