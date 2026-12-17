package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ExposureNeg1: ImageVector
    get() {
        if (_ExposureNeg1 != null) {
            return _ExposureNeg1!!
        }
        _ExposureNeg1 = ImageVector.Builder(
            name = "ExposureNeg1",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(370f, 550f)
                lineTo(150f, 550f)
                quadTo(137f, 550f, 128.5f, 541.5f)
                quadTo(120f, 533f, 120f, 520f)
                quadTo(120f, 507f, 128.5f, 498.5f)
                quadTo(137f, 490f, 150f, 490f)
                lineTo(370f, 490f)
                quadTo(383f, 490f, 391.5f, 498.5f)
                quadTo(400f, 507f, 400f, 520f)
                quadTo(400f, 533f, 391.5f, 541.5f)
                quadTo(383f, 550f, 370f, 550f)
                close()
                moveTo(650f, 293f)
                lineTo(578f, 345f)
                quadTo(567f, 353f, 554f, 350f)
                quadTo(541f, 347f, 533f, 336f)
                quadTo(526f, 325f, 528f, 313f)
                quadTo(530f, 301f, 541f, 293f)
                lineTo(662f, 205f)
                quadTo(665f, 203f, 669f, 201.5f)
                quadTo(673f, 200f, 677f, 200f)
                lineTo(695f, 200f)
                quadTo(706f, 200f, 713f, 207f)
                quadTo(720f, 214f, 720f, 225f)
                lineTo(720f, 725f)
                quadTo(720f, 739f, 709.5f, 749.5f)
                quadTo(699f, 760f, 685f, 760f)
                quadTo(671f, 760f, 660.5f, 749.5f)
                quadTo(650f, 739f, 650f, 725f)
                lineTo(650f, 293f)
                close()
            }
        }.build()
        return _ExposureNeg1!!
    }

@Suppress("ObjectPropertyName")
private var _ExposureNeg1: ImageVector? = null
