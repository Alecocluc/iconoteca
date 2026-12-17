package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ArrowDownwardAlt: ImageVector
    get() {
        if (_ArrowDownwardAlt != null) {
            return _ArrowDownwardAlt!!
        }
        _ArrowDownwardAlt = ImageVector.Builder(
            name = "ArrowDownwardAlt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 603f)
                lineTo(450f, 233f)
                quadTo(450f, 220f, 458.5f, 211.5f)
                quadTo(467f, 203f, 480f, 203f)
                quadTo(493f, 203f, 501.5f, 211.5f)
                quadTo(510f, 220f, 510f, 233f)
                lineTo(510f, 605f)
                lineTo(657f, 458f)
                quadTo(666f, 449f, 678f, 449f)
                quadTo(690f, 449f, 699f, 458f)
                quadTo(708f, 467f, 708f, 479f)
                quadTo(708f, 491f, 699f, 500f)
                lineTo(500f, 699f)
                quadTo(491f, 708f, 479f, 708f)
                quadTo(467f, 708f, 458f, 699f)
                lineTo(259f, 500f)
                quadTo(250f, 491f, 250f, 479f)
                quadTo(250f, 467f, 259f, 458f)
                quadTo(268f, 449f, 280.5f, 448.5f)
                quadTo(293f, 448f, 302f, 457f)
                lineTo(450f, 603f)
                close()
            }
        }.build()
        return _ArrowDownwardAlt!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownwardAlt: ImageVector? = null
