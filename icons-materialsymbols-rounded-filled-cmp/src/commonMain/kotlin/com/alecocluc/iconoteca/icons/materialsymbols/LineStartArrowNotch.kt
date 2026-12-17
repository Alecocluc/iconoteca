package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.LineStartArrowNotch: ImageVector
    get() {
        if (_LineStartArrowNotch != null) {
            return _LineStartArrowNotch!!
        }
        _LineStartArrowNotch = ImageVector.Builder(
            name = "LineStartArrowNotch",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(367f, 510f)
                lineTo(486f, 705f)
                quadTo(492f, 716f, 483.5f, 724f)
                quadTo(475f, 732f, 465f, 725f)
                lineTo(120f, 505f)
                quadTo(106f, 496f, 106f, 480f)
                quadTo(106f, 464f, 120f, 455f)
                lineTo(465f, 235f)
                quadTo(475f, 228f, 483.5f, 236f)
                quadTo(492f, 244f, 486f, 255f)
                lineTo(367f, 450f)
                lineTo(840f, 450f)
                quadTo(853f, 450f, 861.5f, 458.5f)
                quadTo(870f, 467f, 870f, 480f)
                quadTo(870f, 493f, 861.5f, 501.5f)
                quadTo(853f, 510f, 840f, 510f)
                lineTo(367f, 510f)
                close()
            }
        }.build()
        return _LineStartArrowNotch!!
    }

@Suppress("ObjectPropertyName")
private var _LineStartArrowNotch: ImageVector? = null
