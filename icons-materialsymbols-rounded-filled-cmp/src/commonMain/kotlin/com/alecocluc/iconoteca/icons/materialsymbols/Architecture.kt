package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Architecture: ImageVector
    get() {
        if (_Architecture != null) {
            return _Architecture!!
        }
        _Architecture = ImageVector.Builder(
            name = "Architecture",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(440f, 454f)
                lineTo(318f, 790f)
                lineTo(315f, 795f)
                lineTo(290f, 819f)
                quadTo(283f, 826f, 275f, 822.5f)
                quadTo(267f, 819f, 265f, 810f)
                lineTo(260f, 778f)
                quadTo(260f, 779f, 261f, 771f)
                lineTo(387f, 424f)
                quadTo(398f, 435f, 411.5f, 442f)
                quadTo(425f, 449f, 440f, 454f)
                close()
                moveTo(395f, 405f)
                quadTo(360f, 370f, 360f, 320f)
                quadTo(360f, 278f, 384.5f, 245.5f)
                quadTo(409f, 213f, 450f, 204f)
                lineTo(450f, 150f)
                quadTo(450f, 137f, 458.5f, 128.5f)
                quadTo(467f, 120f, 480f, 120f)
                quadTo(493f, 120f, 501.5f, 128.5f)
                quadTo(510f, 137f, 510f, 150f)
                lineTo(510f, 204f)
                quadTo(551f, 213f, 575.5f, 245.5f)
                quadTo(600f, 278f, 600f, 320f)
                quadTo(600f, 370f, 565f, 405f)
                quadTo(530f, 440f, 480f, 440f)
                quadTo(430f, 440f, 395f, 405f)
                close()
                moveTo(522.5f, 362.5f)
                quadTo(540f, 345f, 540f, 320f)
                quadTo(540f, 295f, 522.5f, 277.5f)
                quadTo(505f, 260f, 480f, 260f)
                quadTo(455f, 260f, 437.5f, 277.5f)
                quadTo(420f, 295f, 420f, 320f)
                quadTo(420f, 345f, 437.5f, 362.5f)
                quadTo(455f, 380f, 480f, 380f)
                quadTo(505f, 380f, 522.5f, 362.5f)
                close()
                moveTo(518f, 455f)
                quadTo(533f, 450f, 547f, 443f)
                quadTo(561f, 436f, 572f, 425f)
                lineTo(699f, 771f)
                quadTo(701f, 775f, 699f, 778f)
                lineTo(695f, 810f)
                quadTo(693f, 819f, 685f, 822.5f)
                quadTo(677f, 826f, 670f, 819f)
                lineTo(645f, 795f)
                quadTo(642f, 792f, 642f, 790f)
                lineTo(518f, 455f)
                close()
            }
        }.build()
        return _Architecture!!
    }

@Suppress("ObjectPropertyName")
private var _Architecture: ImageVector? = null
