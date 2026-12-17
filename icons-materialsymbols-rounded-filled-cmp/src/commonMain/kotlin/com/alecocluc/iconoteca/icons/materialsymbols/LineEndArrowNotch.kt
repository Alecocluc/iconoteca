package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.LineEndArrowNotch: ImageVector
    get() {
        if (_LineEndArrowNotch != null) {
            return _LineEndArrowNotch!!
        }
        _LineEndArrowNotch = ImageVector.Builder(
            name = "LineEndArrowNotch",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(495f, 725f)
                quadTo(485f, 732f, 476.5f, 724f)
                quadTo(468f, 716f, 474f, 705f)
                lineTo(593f, 510f)
                lineTo(120f, 510f)
                quadTo(107f, 510f, 98.5f, 501.5f)
                quadTo(90f, 493f, 90f, 480f)
                quadTo(90f, 467f, 98.5f, 458.5f)
                quadTo(107f, 450f, 120f, 450f)
                lineTo(593f, 450f)
                lineTo(474f, 255f)
                quadTo(468f, 244f, 476.5f, 236f)
                quadTo(485f, 228f, 495f, 235f)
                lineTo(840f, 455f)
                quadTo(854f, 464f, 854f, 480f)
                quadTo(854f, 496f, 840f, 505f)
                lineTo(495f, 725f)
                close()
            }
        }.build()
        return _LineEndArrowNotch!!
    }

@Suppress("ObjectPropertyName")
private var _LineEndArrowNotch: ImageVector? = null
