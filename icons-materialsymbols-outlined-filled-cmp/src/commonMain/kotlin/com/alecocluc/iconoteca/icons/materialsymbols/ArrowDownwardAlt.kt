package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ArrowDownwardAlt: ImageVector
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
                moveTo(479f, 720f)
                lineTo(238f, 479f)
                lineTo(280f, 436f)
                lineTo(450f, 603f)
                lineTo(450f, 203f)
                lineTo(510f, 203f)
                lineTo(510f, 605f)
                lineTo(678f, 437f)
                lineTo(720f, 479f)
                lineTo(479f, 720f)
                close()
            }
        }.build()
        return _ArrowDownwardAlt!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowDownwardAlt: ImageVector? = null
