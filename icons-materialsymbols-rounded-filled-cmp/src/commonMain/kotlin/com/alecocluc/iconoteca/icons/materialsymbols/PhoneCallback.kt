package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PhoneCallback: ImageVector
    get() {
        if (_PhoneCallback != null) {
            return _PhoneCallback!!
        }
        _PhoneCallback = ImageVector.Builder(
            name = "PhoneCallback",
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
                moveTo(619f, 383f)
                lineTo(722f, 383f)
                quadTo(735f, 383f, 743.5f, 391.5f)
                quadTo(752f, 400f, 752f, 413f)
                quadTo(752f, 426f, 743.5f, 434.5f)
                quadTo(735f, 443f, 722f, 443f)
                lineTo(545f, 443f)
                quadTo(532f, 443f, 523.5f, 434.5f)
                quadTo(515f, 426f, 515f, 413f)
                lineTo(515f, 236f)
                quadTo(515f, 223f, 523.5f, 214.5f)
                quadTo(532f, 206f, 545f, 206f)
                quadTo(558f, 206f, 566.5f, 214.5f)
                quadTo(575f, 223f, 575f, 236f)
                lineTo(575f, 341f)
                lineTo(791f, 125f)
                quadTo(800f, 116f, 812.5f, 116f)
                quadTo(825f, 116f, 834f, 125f)
                quadTo(843f, 134f, 843f, 146.5f)
                quadTo(843f, 159f, 834f, 168f)
                lineTo(619f, 383f)
                close()
            }
        }.build()
        return _PhoneCallback!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneCallback: ImageVector? = null
