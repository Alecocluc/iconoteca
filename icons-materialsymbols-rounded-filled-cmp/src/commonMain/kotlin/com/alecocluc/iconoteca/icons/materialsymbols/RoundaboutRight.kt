package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.RoundaboutRight: ImageVector
    get() {
        if (_RoundaboutRight != null) {
            return _RoundaboutRight!!
        }
        _RoundaboutRight = ImageVector.Builder(
            name = "RoundaboutRight",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(290f, 810f)
                lineTo(290f, 598f)
                quadTo(199f, 587f, 139.5f, 519f)
                quadTo(80f, 451f, 80f, 360f)
                quadTo(80f, 260f, 150f, 190f)
                quadTo(220f, 120f, 320f, 120f)
                quadTo(411f, 120f, 479f, 179.5f)
                quadTo(547f, 239f, 558f, 330f)
                lineTo(766f, 330f)
                lineTo(697f, 261f)
                quadTo(688f, 252f, 688f, 240f)
                quadTo(688f, 228f, 697f, 219f)
                quadTo(706f, 210f, 718f, 210f)
                quadTo(730f, 210f, 739f, 219f)
                lineTo(859f, 339f)
                quadTo(864f, 344f, 866f, 349f)
                quadTo(868f, 354f, 868f, 360f)
                quadTo(868f, 366f, 866f, 371f)
                quadTo(864f, 376f, 859f, 381f)
                lineTo(739f, 501f)
                quadTo(730f, 510f, 718f, 510f)
                quadTo(706f, 510f, 697f, 501f)
                quadTo(688f, 492f, 688f, 480f)
                quadTo(688f, 468f, 697f, 459f)
                lineTo(766f, 390f)
                lineTo(559f, 390f)
                quadTo(536f, 390f, 518.5f, 376.5f)
                quadTo(501f, 363f, 499f, 341f)
                quadTo(491f, 272f, 440f, 226f)
                quadTo(389f, 180f, 320f, 180f)
                quadTo(245f, 180f, 192.5f, 232.5f)
                quadTo(140f, 285f, 140f, 360f)
                quadTo(140f, 429f, 185.5f, 479.5f)
                quadTo(231f, 530f, 300f, 538f)
                quadTo(322f, 541f, 336f, 558f)
                quadTo(350f, 575f, 350f, 598f)
                lineTo(350f, 810f)
                quadTo(350f, 823f, 341.5f, 831.5f)
                quadTo(333f, 840f, 320f, 840f)
                quadTo(307f, 840f, 298.5f, 831.5f)
                quadTo(290f, 823f, 290f, 810f)
                close()
            }
        }.build()
        return _RoundaboutRight!!
    }

@Suppress("ObjectPropertyName")
private var _RoundaboutRight: ImageVector? = null
