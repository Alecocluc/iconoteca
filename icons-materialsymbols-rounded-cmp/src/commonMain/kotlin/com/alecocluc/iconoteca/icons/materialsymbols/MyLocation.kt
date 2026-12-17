package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.MyLocation: ImageVector
    get() {
        if (_MyLocation != null) {
            return _MyLocation!!
        }
        _MyLocation = ImageVector.Builder(
            name = "MyLocation",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 888f)
                lineTo(450f, 843f)
                quadTo(313f, 829f, 222f, 738f)
                quadTo(131f, 647f, 117f, 510f)
                lineTo(72f, 510f)
                quadTo(59f, 510f, 50.5f, 501.5f)
                quadTo(42f, 493f, 42f, 480f)
                quadTo(42f, 467f, 50.5f, 458.5f)
                quadTo(59f, 450f, 72f, 450f)
                lineTo(117f, 450f)
                quadTo(131f, 313f, 222f, 222f)
                quadTo(313f, 131f, 450f, 117f)
                lineTo(450f, 72f)
                quadTo(450f, 59f, 458.5f, 50.5f)
                quadTo(467f, 42f, 480f, 42f)
                quadTo(493f, 42f, 501.5f, 50.5f)
                quadTo(510f, 59f, 510f, 72f)
                lineTo(510f, 117f)
                quadTo(647f, 131f, 738f, 222f)
                quadTo(829f, 313f, 843f, 450f)
                lineTo(888f, 450f)
                quadTo(901f, 450f, 909.5f, 458.5f)
                quadTo(918f, 467f, 918f, 480f)
                quadTo(918f, 493f, 909.5f, 501.5f)
                quadTo(901f, 510f, 888f, 510f)
                lineTo(843f, 510f)
                quadTo(829f, 647f, 738f, 738f)
                quadTo(647f, 829f, 510f, 843f)
                lineTo(510f, 888f)
                quadTo(510f, 901f, 501.5f, 909.5f)
                quadTo(493f, 918f, 480f, 918f)
                quadTo(467f, 918f, 458.5f, 909.5f)
                quadTo(450f, 901f, 450f, 888f)
                close()
                moveTo(694.5f, 694.5f)
                quadTo(784f, 605f, 784f, 480f)
                quadTo(784f, 355f, 694.5f, 265.5f)
                quadTo(605f, 176f, 480f, 176f)
                quadTo(355f, 176f, 265.5f, 265.5f)
                quadTo(176f, 355f, 176f, 480f)
                quadTo(176f, 605f, 265.5f, 694.5f)
                quadTo(355f, 784f, 480f, 784f)
                quadTo(605f, 784f, 694.5f, 694.5f)
                close()
                moveTo(373.5f, 586.5f)
                quadTo(330f, 543f, 330f, 480f)
                quadTo(330f, 417f, 373.5f, 373.5f)
                quadTo(417f, 330f, 480f, 330f)
                quadTo(543f, 330f, 586.5f, 373.5f)
                quadTo(630f, 417f, 630f, 480f)
                quadTo(630f, 543f, 586.5f, 586.5f)
                quadTo(543f, 630f, 480f, 630f)
                quadTo(417f, 630f, 373.5f, 586.5f)
                close()
                moveTo(544f, 544f)
                quadTo(570f, 518f, 570f, 480f)
                quadTo(570f, 442f, 544f, 416f)
                quadTo(518f, 390f, 480f, 390f)
                quadTo(442f, 390f, 416f, 416f)
                quadTo(390f, 442f, 390f, 480f)
                quadTo(390f, 518f, 416f, 544f)
                quadTo(442f, 570f, 480f, 570f)
                quadTo(518f, 570f, 544f, 544f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _MyLocation!!
    }

@Suppress("ObjectPropertyName")
private var _MyLocation: ImageVector? = null
