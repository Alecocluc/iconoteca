package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.RoundaboutLeft: ImageVector
    get() {
        if (_RoundaboutLeft != null) {
            return _RoundaboutLeft!!
        }
        _RoundaboutLeft = ImageVector.Builder(
            name = "RoundaboutLeft",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(610f, 810f)
                lineTo(610f, 598f)
                quadTo(610f, 575f, 623.5f, 558f)
                quadTo(637f, 541f, 660f, 538f)
                quadTo(729f, 530f, 774.5f, 479.5f)
                quadTo(820f, 429f, 820f, 360f)
                quadTo(820f, 285f, 767.5f, 232.5f)
                quadTo(715f, 180f, 640f, 180f)
                quadTo(571f, 180f, 520f, 226f)
                quadTo(469f, 272f, 461f, 341f)
                quadTo(458f, 361f, 439.5f, 375.5f)
                quadTo(421f, 390f, 401f, 390f)
                lineTo(194f, 390f)
                lineTo(263f, 459f)
                quadTo(272f, 468f, 272f, 480f)
                quadTo(272f, 492f, 263f, 501f)
                quadTo(254f, 510f, 242f, 510f)
                quadTo(230f, 510f, 221f, 501f)
                lineTo(101f, 381f)
                quadTo(96f, 376f, 94f, 371f)
                quadTo(92f, 366f, 92f, 360f)
                quadTo(92f, 354f, 94f, 349f)
                quadTo(96f, 344f, 101f, 339f)
                lineTo(221f, 219f)
                quadTo(230f, 210f, 242f, 210f)
                quadTo(254f, 210f, 263f, 219f)
                quadTo(272f, 228f, 272f, 240f)
                quadTo(272f, 252f, 263f, 261f)
                lineTo(194f, 330f)
                lineTo(402f, 330f)
                quadTo(413f, 239f, 481.5f, 179.5f)
                quadTo(550f, 120f, 640f, 120f)
                quadTo(740f, 120f, 810f, 190f)
                quadTo(880f, 260f, 880f, 360f)
                quadTo(880f, 450f, 820.5f, 518.5f)
                quadTo(761f, 587f, 670f, 598f)
                lineTo(670f, 810f)
                quadTo(670f, 823f, 661.5f, 831.5f)
                quadTo(653f, 840f, 640f, 840f)
                quadTo(627f, 840f, 618.5f, 831.5f)
                quadTo(610f, 823f, 610f, 810f)
                close()
            }
        }.build()
        return _RoundaboutLeft!!
    }

@Suppress("ObjectPropertyName")
private var _RoundaboutLeft: ImageVector? = null
