package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.HorizontalAlignLeft: ImageVector
    get() {
        if (_HorizontalAlignLeft != null) {
            return _HorizontalAlignLeft!!
        }
        _HorizontalAlignLeft = ImageVector.Builder(
            name = "HorizontalAlignLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128.5f, 791.5f)
                quadTo(120f, 783f, 120f, 770f)
                lineTo(120f, 190f)
                quadTo(120f, 177f, 128.5f, 168.5f)
                quadTo(137f, 160f, 150f, 160f)
                quadTo(163f, 160f, 171.5f, 168.5f)
                quadTo(180f, 177f, 180f, 190f)
                lineTo(180f, 770f)
                quadTo(180f, 783f, 171.5f, 791.5f)
                quadTo(163f, 800f, 150f, 800f)
                quadTo(137f, 800f, 128.5f, 791.5f)
                close()
                moveTo(356f, 510f)
                lineTo(452f, 606f)
                quadTo(461f, 615f, 460.5f, 627f)
                quadTo(460f, 639f, 451f, 648f)
                quadTo(442f, 657f, 429.5f, 657f)
                quadTo(417f, 657f, 408f, 648f)
                lineTo(261f, 501f)
                quadTo(256f, 496f, 254f, 491f)
                quadTo(252f, 486f, 252f, 480f)
                quadTo(252f, 474f, 254f, 469f)
                quadTo(256f, 464f, 261f, 459f)
                lineTo(413f, 307f)
                quadTo(422f, 298f, 434.5f, 298.5f)
                quadTo(447f, 299f, 456f, 308f)
                quadTo(465f, 317f, 465f, 329.5f)
                quadTo(465f, 342f, 456f, 351f)
                lineTo(356f, 450f)
                lineTo(810f, 450f)
                quadTo(823f, 450f, 831.5f, 458.5f)
                quadTo(840f, 467f, 840f, 480f)
                quadTo(840f, 493f, 831.5f, 501.5f)
                quadTo(823f, 510f, 810f, 510f)
                lineTo(356f, 510f)
                close()
            }
        }.build()
        return _HorizontalAlignLeft!!
    }

@Suppress("ObjectPropertyName")
private var _HorizontalAlignLeft: ImageVector? = null
