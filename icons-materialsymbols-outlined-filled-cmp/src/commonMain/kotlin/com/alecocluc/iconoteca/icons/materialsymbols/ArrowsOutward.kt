package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ArrowsOutward: ImageVector
    get() {
        if (_ArrowsOutward != null) {
            return _ArrowsOutward!!
        }
        _ArrowsOutward = ImageVector.Builder(
            name = "ArrowsOutward",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(693f, 667f)
                lineTo(650f, 624f)
                lineTo(764f, 511f)
                lineTo(510f, 511f)
                lineTo(510f, 450f)
                lineTo(764f, 450f)
                lineTo(651f, 338f)
                lineTo(694f, 295f)
                lineTo(879f, 481f)
                lineTo(693f, 667f)
                close()
                moveTo(266f, 667f)
                lineTo(80f, 481f)
                lineTo(266f, 295f)
                lineTo(308f, 338f)
                lineTo(195f, 450f)
                lineTo(450f, 450f)
                lineTo(450f, 511f)
                lineTo(194f, 511f)
                lineTo(308f, 624f)
                lineTo(266f, 667f)
                close()
            }
        }.build()
        return _ArrowsOutward!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsOutward: ImageVector? = null
