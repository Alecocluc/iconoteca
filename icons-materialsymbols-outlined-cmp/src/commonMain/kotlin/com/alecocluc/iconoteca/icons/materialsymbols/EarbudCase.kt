package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.EarbudCase: ImageVector
    get() {
        if (_EarbudCase != null) {
            return _EarbudCase!!
        }
        _EarbudCase = ImageVector.Builder(
            name = "EarbudCase",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(274f, 840f)
                quadTo(210.48f, 840f, 165.24f, 794.76f)
                quadTo(120f, 749.52f, 120f, 686f)
                lineTo(120f, 273f)
                quadTo(120f, 209f, 165.24f, 164.5f)
                quadTo(210.48f, 120f, 274f, 120f)
                lineTo(687f, 120f)
                quadTo(750.11f, 120f, 795.06f, 164.94f)
                quadTo(840f, 209.89f, 840f, 273f)
                lineTo(840f, 686f)
                quadTo(840f, 749.52f, 795.5f, 794.76f)
                quadTo(751f, 840f, 687f, 840f)
                lineTo(274f, 840f)
                close()
                moveTo(180f, 468f)
                lineTo(180f, 686f)
                quadTo(180f, 724.77f, 207.61f, 752.39f)
                quadTo(235.23f, 780f, 274f, 780f)
                lineTo(687f, 780f)
                quadTo(726f, 780f, 753f, 752.39f)
                quadTo(780f, 724.77f, 780f, 686f)
                lineTo(780f, 468f)
                lineTo(675f, 468f)
                lineTo(675f, 573f)
                quadTo(675f, 597.75f, 657.38f, 615.37f)
                quadTo(639.75f, 633f, 615f, 633f)
                lineTo(345f, 633f)
                quadTo(320.25f, 633f, 302.63f, 615.37f)
                quadTo(285f, 597.75f, 285f, 573f)
                lineTo(285f, 468f)
                lineTo(180f, 468f)
                close()
                moveTo(345f, 468f)
                lineTo(345f, 573f)
                lineTo(615f, 573f)
                lineTo(615f, 468f)
                lineTo(345f, 468f)
                close()
                moveTo(180f, 408f)
                lineTo(780f, 408f)
                lineTo(780f, 273f)
                quadTo(780f, 234.64f, 752.68f, 207.32f)
                quadTo(725.36f, 180f, 687f, 180f)
                lineTo(274f, 180f)
                quadTo(235.23f, 180f, 207.61f, 207f)
                quadTo(180f, 234f, 180f, 273f)
                lineTo(180f, 408f)
                close()
            }
        }.build()
        return _EarbudCase!!
    }

@Suppress("ObjectPropertyName")
private var _EarbudCase: ImageVector? = null
