package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Taunt: ImageVector
    get() {
        if (_Taunt != null) {
            return _Taunt!!
        }
        _Taunt = ImageVector.Builder(
            name = "Taunt",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(204f, 542f)
                quadTo(183f, 553f, 160f, 547.5f)
                quadTo(137f, 542f, 126f, 521f)
                quadTo(113f, 496f, 121.5f, 469f)
                quadTo(130f, 442f, 157f, 433f)
                lineTo(470f, 327f)
                quadTo(481f, 323f, 491.43f, 328.17f)
                quadTo(501.86f, 333.34f, 508.82f, 346.86f)
                quadTo(515f, 358f, 510.82f, 369.92f)
                quadTo(506.64f, 381.85f, 496f, 388f)
                lineTo(204f, 542f)
                close()
                moveTo(310f, 840f)
                quadTo(285.25f, 840f, 267.63f, 822.37f)
                quadTo(250f, 804.75f, 250f, 780f)
                lineTo(250f, 586f)
                lineTo(567.87f, 418.09f)
                quadTo(582f, 410f, 587.5f, 394.5f)
                quadTo(593f, 379f, 585f, 365f)
                lineTo(778f, 269f)
                quadTo(789f, 264f, 800.95f, 268.95f)
                quadTo(812.9f, 273.89f, 820.6f, 289.11f)
                quadTo(826f, 299f, 823.5f, 309f)
                quadTo(821f, 319f, 812f, 326f)
                lineTo(550f, 522f)
                lineTo(550f, 780f)
                quadTo(550f, 804.75f, 532.38f, 822.37f)
                quadTo(514.75f, 840f, 490f, 840f)
                lineTo(310f, 840f)
                close()
                moveTo(208f, 341.9f)
                quadTo(170f, 303.8f, 170f, 249.9f)
                quadTo(170f, 196f, 208.1f, 158f)
                quadTo(246.2f, 120f, 300.1f, 120f)
                quadTo(354f, 120f, 392f, 158.1f)
                quadTo(430f, 196.2f, 430f, 250.1f)
                quadTo(430f, 304f, 391.9f, 342f)
                quadTo(353.8f, 380f, 299.9f, 380f)
                quadTo(246f, 380f, 208f, 341.9f)
                close()
            }
        }.build()
        return _Taunt!!
    }

@Suppress("ObjectPropertyName")
private var _Taunt: ImageVector? = null
