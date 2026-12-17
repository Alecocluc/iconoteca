package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.WaterfallChart: ImageVector
    get() {
        if (_WaterfallChart != null) {
            return _WaterfallChart!!
        }
        _WaterfallChart = ImageVector.Builder(
            name = "WaterfallChart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 800f)
                lineTo(120f, 575f)
                lineTo(222f, 575f)
                lineTo(222f, 800f)
                lineTo(120f, 800f)
                close()
                moveTo(327f, 552f)
                lineTo(327f, 367f)
                lineTo(428f, 367f)
                lineTo(428f, 552f)
                lineTo(327f, 552f)
                close()
                moveTo(533f, 344f)
                lineTo(533f, 160f)
                lineTo(634f, 160f)
                lineTo(634f, 344f)
                lineTo(533f, 344f)
                close()
                moveTo(739f, 800f)
                lineTo(739f, 160f)
                lineTo(840f, 160f)
                lineTo(840f, 800f)
                lineTo(739f, 800f)
                close()
            }
        }.build()
        return _WaterfallChart!!
    }

@Suppress("ObjectPropertyName")
private var _WaterfallChart: ImageVector? = null
