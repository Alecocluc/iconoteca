package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.VerticalAlignTop: ImageVector
    get() {
        if (_VerticalAlignTop != null) {
            return _VerticalAlignTop!!
        }
        _VerticalAlignTop = ImageVector.Builder(
            name = "VerticalAlignTop",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(190f, 180f)
                quadTo(177f, 180f, 168.5f, 171.5f)
                quadTo(160f, 163f, 160f, 150f)
                quadTo(160f, 137f, 168.5f, 128.5f)
                quadTo(177f, 120f, 190f, 120f)
                lineTo(770f, 120f)
                quadTo(783f, 120f, 791.5f, 128.5f)
                quadTo(800f, 137f, 800f, 150f)
                quadTo(800f, 163f, 791.5f, 171.5f)
                quadTo(783f, 180f, 770f, 180f)
                lineTo(190f, 180f)
                close()
                moveTo(458.5f, 831.5f)
                quadTo(450f, 823f, 450f, 810f)
                lineTo(450f, 356f)
                lineTo(350f, 456f)
                quadTo(341f, 465f, 328.5f, 465f)
                quadTo(316f, 465f, 307f, 456f)
                quadTo(298f, 447f, 298f, 434.5f)
                quadTo(298f, 422f, 307f, 413f)
                lineTo(459f, 261f)
                quadTo(464f, 256f, 469f, 254f)
                quadTo(474f, 252f, 480f, 252f)
                quadTo(486f, 252f, 491f, 254f)
                quadTo(496f, 256f, 501f, 261f)
                lineTo(648f, 408f)
                quadTo(657f, 417f, 657f, 429.5f)
                quadTo(657f, 442f, 648f, 451f)
                quadTo(639f, 460f, 627f, 460.5f)
                quadTo(615f, 461f, 606f, 452f)
                lineTo(510f, 356f)
                lineTo(510f, 810f)
                quadTo(510f, 823f, 501.5f, 831.5f)
                quadTo(493f, 840f, 480f, 840f)
                quadTo(467f, 840f, 458.5f, 831.5f)
                close()
            }
        }.build()
        return _VerticalAlignTop!!
    }

@Suppress("ObjectPropertyName")
private var _VerticalAlignTop: ImageVector? = null
