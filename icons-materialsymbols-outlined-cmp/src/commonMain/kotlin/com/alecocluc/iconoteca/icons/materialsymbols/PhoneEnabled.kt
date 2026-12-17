package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.PhoneEnabled: ImageVector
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
                quadTo(145.71f, 840f, 132.86f, 827.14f)
                quadTo(120f, 814.29f, 120f, 795f)
                lineTo(120f, 660f)
                quadTo(120f, 645.09f, 130f, 633.04f)
                quadTo(140f, 621f, 155f, 617f)
                lineTo(274f, 591f)
                quadTo(286.7f, 589f, 299.85f, 593f)
                quadTo(313f, 597f, 323f, 608f)
                lineTo(418f, 706f)
                quadTo(463f, 682f, 504f, 650.5f)
                quadTo(545f, 619f, 582f, 581f)
                quadTo(617f, 547f, 646f, 509f)
                quadTo(675f, 471f, 701f, 427f)
                lineTo(601.23f, 326.23f)
                quadTo(593f, 318f, 590.5f, 306.5f)
                quadTo(588f, 295f, 590.07f, 280.64f)
                lineTo(617f, 155f)
                quadTo(621f, 140f, 631f, 130f)
                quadTo(641f, 120f, 655f, 120f)
                lineTo(795f, 120f)
                quadTo(814.29f, 120f, 827.14f, 132.86f)
                quadTo(840f, 145.71f, 840f, 165f)
                quadTo(840f, 281f, 784f, 401.5f)
                quadTo(728f, 522f, 625f, 625f)
                quadTo(522f, 728f, 401.5f, 784f)
                quadTo(281f, 840f, 165f, 840f)
                close()
                moveTo(731f, 372f)
                quadTo(756f, 312f, 768f, 265.5f)
                quadTo(780f, 219f, 780f, 180f)
                lineTo(673f, 180f)
                lineTo(650f, 290f)
                lineTo(731f, 372f)
                close()
                moveTo(362f, 735f)
                lineTo(283f, 652f)
                lineTo(180f, 673f)
                lineTo(180f, 780f)
                quadTo(225f, 778f, 273f, 766f)
                quadTo(321f, 754f, 362f, 735f)
                close()
                moveTo(731f, 372f)
                close()
                moveTo(362f, 735f)
                close()
            }
        }.build()
        return _PhoneEnabled!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneEnabled: ImageVector? = null
