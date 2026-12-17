package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PhoneCancel: ImageVector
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
                quadTo(120f, 146f, 133f, 133f)
                quadTo(146f, 120f, 165f, 120f)
                lineTo(305f, 120f)
                quadTo(319f, 120f, 329.5f, 130f)
                quadTo(340f, 140f, 343f, 155f)
                lineTo(370f, 281f)
                quadTo(372f, 295f, 369.5f, 306.5f)
                quadTo(367f, 318f, 359f, 326f)
                lineTo(259f, 427f)
                quadTo(285f, 471f, 314.5f, 508.5f)
                quadTo(344f, 546f, 378f, 581f)
                quadTo(416f, 619f, 456.5f, 650.5f)
                quadTo(497f, 682f, 542f, 706f)
                lineTo(637f, 608f)
                quadTo(647f, 597f, 660f, 592.5f)
                quadTo(673f, 588f, 686f, 591f)
                lineTo(805f, 617f)
                quadTo(820f, 620f, 830f, 632.5f)
                quadTo(840f, 645f, 840f, 660f)
                lineTo(840f, 795f)
                quadTo(840f, 814f, 827f, 827f)
                quadTo(814f, 840f, 795f, 840f)
                close()
                moveTo(715f, 288f)
                lineTo(652f, 350f)
                quadTo(643f, 358f, 631f, 358.5f)
                quadTo(619f, 359f, 610f, 350f)
                quadTo(601f, 341f, 601.5f, 329f)
                quadTo(602f, 317f, 610f, 308f)
                lineTo(672f, 245f)
                lineTo(610f, 183f)
                quadTo(601f, 174f, 601f, 162f)
                quadTo(601f, 150f, 610f, 141f)
                quadTo(619f, 132f, 631f, 132.5f)
                quadTo(643f, 133f, 652f, 141f)
                lineTo(715f, 203f)
                lineTo(777f, 141f)
                quadTo(786f, 132f, 798f, 132f)
                quadTo(810f, 132f, 819f, 141f)
                quadTo(828f, 150f, 828f, 162f)
                quadTo(828f, 174f, 819f, 183f)
                lineTo(757f, 245f)
                lineTo(819f, 308f)
                quadTo(827f, 317f, 827.5f, 329f)
                quadTo(828f, 341f, 819f, 350f)
                quadTo(810f, 359f, 798f, 359f)
                quadTo(786f, 359f, 777f, 350f)
                lineTo(715f, 288f)
                close()
            }
        }.build()
        return _PhoneCancel!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneCancel: ImageVector? = null
