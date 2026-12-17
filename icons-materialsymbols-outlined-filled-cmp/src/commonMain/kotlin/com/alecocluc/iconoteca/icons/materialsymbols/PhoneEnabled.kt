package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.PhoneEnabled: ImageVector
    get() {
        if (_PhoneEnabled != null) {
            return _PhoneEnabled!!
        }
        _PhoneEnabled = ImageVector.Builder(
            name = "PhoneEnabled",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(165f, 840f)
                quadTo(146f, 840f, 133f, 827f)
                quadTo(120f, 814f, 120f, 795f)
                lineTo(120f, 660f)
                quadTo(120f, 645f, 130f, 633f)
                quadTo(140f, 621f, 155f, 617f)
                lineTo(274f, 591f)
                quadTo(287f, 589f, 300f, 593f)
                quadTo(313f, 597f, 323f, 608f)
                lineTo(418f, 706f)
                quadTo(463f, 682f, 504f, 650.5f)
                quadTo(545f, 619f, 582f, 581f)
                quadTo(617f, 547f, 646f, 509f)
                quadTo(675f, 471f, 701f, 427f)
                lineTo(601f, 326f)
                quadTo(593f, 318f, 590.5f, 306.5f)
                quadTo(588f, 295f, 590f, 281f)
                lineTo(617f, 155f)
                quadTo(621f, 140f, 631f, 130f)
                quadTo(641f, 120f, 655f, 120f)
                lineTo(795f, 120f)
                quadTo(814f, 120f, 827f, 133f)
                quadTo(840f, 146f, 840f, 165f)
                quadTo(840f, 281f, 784f, 401.5f)
                quadTo(728f, 522f, 625f, 625f)
                quadTo(522f, 728f, 401.5f, 784f)
                quadTo(281f, 840f, 165f, 840f)
                close()
            }
        }.build()
        return _PhoneEnabled!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneEnabled: ImageVector? = null
