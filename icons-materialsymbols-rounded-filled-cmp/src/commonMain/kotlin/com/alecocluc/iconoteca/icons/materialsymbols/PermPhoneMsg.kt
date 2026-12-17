package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PermPhoneMsg: ImageVector
    get() {
        if (_PermPhoneMsg != null) {
            return _PermPhoneMsg!!
        }
        _PermPhoneMsg = ImageVector.Builder(
            name = "PermPhoneMsg",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(496f, 436f)
                lineTo(496f, 150f)
                quadTo(496f, 137f, 504.5f, 128.5f)
                quadTo(513f, 120f, 526f, 120f)
                lineTo(810f, 120f)
                quadTo(823f, 120f, 831.5f, 128.5f)
                quadTo(840f, 137f, 840f, 150f)
                lineTo(840f, 342f)
                quadTo(840f, 355f, 831.5f, 363.5f)
                quadTo(823f, 372f, 810f, 372f)
                lineTo(600f, 372f)
                lineTo(521f, 447f)
                quadTo(513f, 454f, 504.5f, 450f)
                quadTo(496f, 446f, 496f, 436f)
                close()
                moveTo(795f, 840f)
                quadTo(679f, 840f, 558.5f, 784f)
                quadTo(438f, 728f, 335f, 625f)
                quadTo(232f, 522f, 176f, 401.5f)
                quadTo(120f, 281f, 120f, 165f)
                quadTo(120f, 146f, 133f, 133f)
                quadTo(146f, 120f, 165f, 120f)
                lineTo(305f, 120f)
                quadTo(319f, 120f, 329f, 130f)
                quadTo(339f, 140f, 343f, 155f)
                lineTo(370f, 281f)
                quadTo(372f, 295f, 369.5f, 306.5f)
                quadTo(367f, 318f, 359f, 326f)
                lineTo(259f, 427f)
                quadTo(285f, 471f, 314f, 509f)
                quadTo(343f, 547f, 378f, 581f)
                quadTo(415f, 619f, 456f, 650.5f)
                quadTo(497f, 682f, 542f, 706f)
                lineTo(637f, 608f)
                quadTo(647f, 597f, 660f, 593f)
                quadTo(673f, 589f, 686f, 591f)
                lineTo(805f, 617f)
                quadTo(820f, 621f, 830f, 633f)
                quadTo(840f, 645f, 840f, 660f)
                lineTo(840f, 795f)
                quadTo(840f, 814f, 827f, 827f)
                quadTo(814f, 840f, 795f, 840f)
                close()
            }
        }.build()
        return _PermPhoneMsg!!
    }

@Suppress("ObjectPropertyName")
private var _PermPhoneMsg: ImageVector? = null
