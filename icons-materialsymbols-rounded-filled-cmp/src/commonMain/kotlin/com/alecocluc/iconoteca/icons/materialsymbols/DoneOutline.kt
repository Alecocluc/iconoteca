package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.DoneOutline: ImageVector
    get() {
        if (_DoneOutline != null) {
            return _DoneOutline!!
        }
        _DoneOutline = ImageVector.Builder(
            name = "DoneOutline",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(381f, 718f)
                lineTo(834f, 265f)
                lineTo(791f, 222f)
                lineTo(381f, 632f)
                lineTo(170f, 421f)
                lineTo(127f, 464f)
                lineTo(381f, 718f)
                close()
                moveTo(339f, 761f)
                lineTo(84f, 506f)
                quadTo(75f, 497f, 71f, 486f)
                quadTo(67f, 475f, 67f, 464f)
                quadTo(67f, 453f, 71f, 442f)
                quadTo(75f, 431f, 84f, 422f)
                lineTo(128f, 378f)
                quadTo(137f, 369f, 148f, 365f)
                quadTo(159f, 361f, 170f, 361f)
                quadTo(181f, 361f, 192f, 365f)
                quadTo(203f, 369f, 212f, 378f)
                lineTo(381f, 547f)
                lineTo(749f, 179f)
                quadTo(758f, 170f, 769f, 166f)
                quadTo(780f, 162f, 791f, 162f)
                quadTo(802f, 162f, 813f, 166f)
                quadTo(824f, 170f, 833f, 179f)
                lineTo(877f, 223f)
                quadTo(886f, 232f, 890f, 243f)
                quadTo(894f, 254f, 894f, 265f)
                quadTo(894f, 276f, 890f, 287f)
                quadTo(886f, 298f, 877f, 307f)
                lineTo(423f, 761f)
                quadTo(414f, 770f, 403f, 774f)
                quadTo(392f, 778f, 381f, 778f)
                quadTo(370f, 778f, 359f, 774f)
                quadTo(348f, 770f, 339f, 761f)
                close()
            }
        }.build()
        return _DoneOutline!!
    }

@Suppress("ObjectPropertyName")
private var _DoneOutline: ImageVector? = null
