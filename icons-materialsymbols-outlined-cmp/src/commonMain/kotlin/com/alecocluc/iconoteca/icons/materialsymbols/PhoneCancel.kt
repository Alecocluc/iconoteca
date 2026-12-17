package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.PhoneCancel: ImageVector
    get() {
        if (_PhoneCancel != null) {
            return _PhoneCancel!!
        }
        _PhoneCancel = ImageVector.Builder(
            name = "PhoneCancel",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(795f, 840f)
                quadTo(679f, 840f, 558.5f, 784f)
                quadTo(438f, 728f, 335f, 625f)
                quadTo(232f, 522f, 176f, 401.5f)
                quadTo(120f, 281f, 120f, 165f)
                quadTo(120f, 145.71f, 132.86f, 132.86f)
                quadTo(145.71f, 120f, 165f, 120f)
                lineTo(305f, 120f)
                quadTo(318.61f, 120f, 329.31f, 130f)
                quadTo(340f, 140f, 343f, 155f)
                lineTo(369.93f, 280.64f)
                quadTo(372f, 295f, 369.5f, 306.5f)
                quadTo(367f, 318f, 358.77f, 326.23f)
                lineTo(259f, 427f)
                quadTo(285f, 471f, 314.5f, 508.5f)
                quadTo(344f, 546f, 378f, 581f)
                quadTo(416f, 619f, 456.5f, 650.5f)
                quadTo(497f, 682f, 542f, 706f)
                lineTo(637f, 608f)
                quadTo(647f, 597f, 660f, 592.5f)
                quadTo(673f, 588f, 686f, 591f)
                lineTo(805f, 617f)
                quadTo(820.31f, 620.36f, 830.16f, 632.68f)
                quadTo(840f, 645f, 840f, 660f)
                lineTo(840f, 795f)
                quadTo(840f, 814.29f, 827.14f, 827.14f)
                quadTo(814.29f, 840f, 795f, 840f)
                close()
                moveTo(229f, 372f)
                lineTo(310f, 290f)
                lineTo(287f, 180f)
                lineTo(180f, 180f)
                quadTo(182f, 222f, 193.5f, 268.5f)
                quadTo(205f, 315f, 229f, 372f)
                close()
                moveTo(598f, 735f)
                quadTo(639f, 754f, 687f, 766f)
                quadTo(735f, 778f, 780f, 780f)
                lineTo(780f, 673f)
                lineTo(677f, 652f)
                lineTo(598f, 735f)
                close()
                moveTo(229f, 372f)
                close()
                moveTo(598f, 735f)
                close()
                moveTo(631f, 371f)
                lineTo(589f, 329f)
                lineTo(672f, 245f)
                lineTo(589f, 162f)
                lineTo(631f, 120f)
                lineTo(715f, 203f)
                lineTo(798f, 120f)
                lineTo(840f, 162f)
                lineTo(757f, 245f)
                lineTo(840f, 329f)
                lineTo(798f, 371f)
                lineTo(715f, 288f)
                lineTo(631f, 371f)
                close()
            }
        }.build()
        return _PhoneCancel!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneCancel: ImageVector? = null
