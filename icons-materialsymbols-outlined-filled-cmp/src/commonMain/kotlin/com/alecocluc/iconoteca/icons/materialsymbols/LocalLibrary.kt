package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.LocalLibrary: ImageVector
    get() {
        if (_LocalLibrary != null) {
            return _LocalLibrary!!
        }
        _LocalLibrary = ImageVector.Builder(
            name = "LocalLibrary",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 900f)
                quadTo(402f, 831f, 309.5f, 794f)
                quadTo(217f, 757f, 120f, 757f)
                lineTo(120f, 328f)
                quadTo(214f, 328f, 306.5f, 371f)
                quadTo(399f, 414f, 480f, 491f)
                quadTo(561f, 414f, 653.5f, 371f)
                quadTo(746f, 328f, 840f, 328f)
                lineTo(840f, 757f)
                quadTo(743f, 757f, 650.5f, 794f)
                quadTo(558f, 831f, 480f, 900f)
                close()
                moveTo(373.5f, 303.5f)
                quadTo(329f, 259f, 329f, 194f)
                quadTo(329f, 129f, 373.5f, 84.5f)
                quadTo(418f, 40f, 483f, 40f)
                quadTo(548f, 40f, 592.5f, 84.5f)
                quadTo(637f, 129f, 637f, 194f)
                quadTo(637f, 259f, 592.5f, 303.5f)
                quadTo(548f, 348f, 483f, 348f)
                quadTo(418f, 348f, 373.5f, 303.5f)
                close()
            }
        }.build()
        return _LocalLibrary!!
    }

@Suppress("ObjectPropertyName")
private var _LocalLibrary: ImageVector? = null
