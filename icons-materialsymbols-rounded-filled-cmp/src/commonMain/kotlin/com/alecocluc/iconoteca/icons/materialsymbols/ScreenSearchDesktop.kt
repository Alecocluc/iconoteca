package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ScreenSearchDesktop: ImageVector
    get() {
        if (_ScreenSearchDesktop != null) {
            return _ScreenSearchDesktop!!
        }
        _ScreenSearchDesktop = ImageVector.Builder(
            name = "ScreenSearchDesktop",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(458f, 540f)
                quadTo(480f, 540f, 499.5f, 532.5f)
                quadTo(519f, 525f, 538f, 514f)
                lineTo(607f, 583f)
                quadTo(614f, 590f, 623f, 590f)
                quadTo(632f, 590f, 639f, 583f)
                quadTo(646f, 576f, 646f, 567f)
                quadTo(646f, 558f, 639f, 551f)
                lineTo(567f, 479f)
                quadTo(578f, 462f, 585.5f, 443.5f)
                quadTo(593f, 425f, 593f, 405f)
                quadTo(593f, 348f, 554f, 309f)
                quadTo(515f, 270f, 458f, 270f)
                quadTo(401f, 270f, 362f, 309f)
                quadTo(323f, 348f, 323f, 405f)
                quadTo(323f, 462f, 362f, 501f)
                quadTo(401f, 540f, 458f, 540f)
                close()
                moveTo(458f, 490f)
                quadTo(423f, 490f, 398f, 465f)
                quadTo(373f, 440f, 373f, 405f)
                quadTo(373f, 370f, 398f, 345f)
                quadTo(423f, 320f, 458f, 320f)
                quadTo(493f, 320f, 518f, 345f)
                quadTo(543f, 370f, 543f, 405f)
                quadTo(543f, 440f, 518f, 465f)
                quadTo(493f, 490f, 458f, 490f)
                close()
                moveTo(70f, 840f)
                quadTo(57f, 840f, 48.5f, 831.5f)
                quadTo(40f, 823f, 40f, 810f)
                quadTo(40f, 797f, 48.5f, 788.5f)
                quadTo(57f, 780f, 70f, 780f)
                lineTo(890f, 780f)
                quadTo(903f, 780f, 911.5f, 788.5f)
                quadTo(920f, 797f, 920f, 810f)
                quadTo(920f, 823f, 911.5f, 831.5f)
                quadTo(903f, 840f, 890f, 840f)
                lineTo(70f, 840f)
                close()
                moveTo(140f, 720f)
                quadTo(116f, 720f, 98f, 702f)
                quadTo(80f, 684f, 80f, 660f)
                lineTo(80f, 180f)
                quadTo(80f, 156f, 98f, 138f)
                quadTo(116f, 120f, 140f, 120f)
                lineTo(820f, 120f)
                quadTo(844f, 120f, 862f, 138f)
                quadTo(880f, 156f, 880f, 180f)
                lineTo(880f, 660f)
                quadTo(880f, 684f, 862f, 702f)
                quadTo(844f, 720f, 820f, 720f)
                lineTo(140f, 720f)
                close()
            }
        }.build()
        return _ScreenSearchDesktop!!
    }

@Suppress("ObjectPropertyName")
private var _ScreenSearchDesktop: ImageVector? = null
