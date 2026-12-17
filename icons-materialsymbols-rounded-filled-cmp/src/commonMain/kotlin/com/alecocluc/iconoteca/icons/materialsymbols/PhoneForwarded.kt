package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.PhoneForwarded: ImageVector
    get() {
        if (_PhoneForwarded != null) {
            return _PhoneForwarded!!
        }
        _PhoneForwarded = ImageVector.Builder(
            name = "PhoneForwarded",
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
                moveTo(767f, 259f)
                lineTo(556f, 259f)
                quadTo(543f, 259f, 534.5f, 250.5f)
                quadTo(526f, 242f, 526f, 229f)
                quadTo(526f, 216f, 534.5f, 207.5f)
                quadTo(543f, 199f, 556f, 199f)
                lineTo(767f, 199f)
                lineTo(711f, 143f)
                quadTo(702f, 134f, 702.5f, 122f)
                quadTo(703f, 110f, 712f, 101f)
                quadTo(721f, 92f, 733f, 92f)
                quadTo(745f, 92f, 754f, 101f)
                lineTo(861f, 208f)
                quadTo(870f, 217f, 870f, 229f)
                quadTo(870f, 241f, 861f, 250f)
                lineTo(751f, 359f)
                quadTo(742f, 368f, 729f, 368f)
                quadTo(716f, 368f, 708f, 358f)
                quadTo(700f, 349f, 700.5f, 337f)
                quadTo(701f, 325f, 709f, 317f)
                lineTo(767f, 259f)
                close()
            }
        }.build()
        return _PhoneForwarded!!
    }

@Suppress("ObjectPropertyName")
private var _PhoneForwarded: ImageVector? = null
