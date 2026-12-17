package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ExposurePlus1: ImageVector
    get() {
        if (_ExposurePlus1 != null) {
            return _ExposurePlus1!!
        }
        _ExposurePlus1 = ImageVector.Builder(
            name = "ExposurePlus1",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(250f, 550f)
                lineTo(150f, 550f)
                quadTo(137.25f, 550f, 128.63f, 541.32f)
                quadTo(120f, 532.65f, 120f, 519.82f)
                quadTo(120f, 507f, 128.63f, 498.5f)
                quadTo(137.25f, 490f, 150f, 490f)
                lineTo(250f, 490f)
                lineTo(250f, 390f)
                quadTo(250f, 377.25f, 258.68f, 368.62f)
                quadTo(267.35f, 360f, 280.18f, 360f)
                quadTo(293f, 360f, 301.5f, 368.62f)
                quadTo(310f, 377.25f, 310f, 390f)
                lineTo(310f, 490f)
                lineTo(410f, 490f)
                quadTo(422.75f, 490f, 431.38f, 498.68f)
                quadTo(440f, 507.35f, 440f, 520.18f)
                quadTo(440f, 533f, 431.38f, 541.5f)
                quadTo(422.75f, 550f, 410f, 550f)
                lineTo(310f, 550f)
                lineTo(310f, 650f)
                quadTo(310f, 662.75f, 301.32f, 671.37f)
                quadTo(292.65f, 680f, 279.82f, 680f)
                quadTo(267f, 680f, 258.5f, 671.37f)
                quadTo(250f, 662.75f, 250f, 650f)
                lineTo(250f, 550f)
                close()
                moveTo(650f, 293f)
                lineTo(578f, 345f)
                quadTo(567f, 353f, 554f, 350f)
                quadTo(541f, 347f, 533.11f, 335.62f)
                quadTo(526f, 325f, 528f, 313f)
                quadTo(530f, 301f, 541f, 293f)
                lineTo(662f, 205f)
                quadTo(665f, 203f, 668.75f, 201.5f)
                quadTo(672.5f, 200f, 676.67f, 200f)
                lineTo(695f, 200f)
                quadTo(705.94f, 200f, 712.97f, 207.03f)
                quadTo(720f, 214.06f, 720f, 225f)
                lineTo(720f, 725f)
                quadTo(720f, 739f, 709.5f, 749.5f)
                quadTo(699f, 760f, 685f, 760f)
                quadTo(671f, 760f, 660.5f, 749.5f)
                quadTo(650f, 739f, 650f, 725f)
                lineTo(650f, 293f)
                close()
            }
        }.build()
        return _ExposurePlus1!!
    }

@Suppress("ObjectPropertyName")
private var _ExposurePlus1: ImageVector? = null
