package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Directions: ImageVector
    get() {
        if (_Directions != null) {
            return _Directions!!
        }
        _Directions = ImageVector.Builder(
            name = "Directions",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(380f, 470f)
                lineTo(564f, 470f)
                lineTo(564f, 519f)
                quadTo(564f, 529.5f, 573.5f, 533.25f)
                quadTo(583f, 537f, 590f, 530f)
                lineTo(659f, 461f)
                quadTo(668f, 451.73f, 668f, 439.36f)
                quadTo(668f, 427f, 659f, 418f)
                lineTo(590f, 349f)
                quadTo(583f, 342f, 573.5f, 345.75f)
                quadTo(564f, 349.5f, 564f, 360f)
                lineTo(564f, 410f)
                lineTo(350f, 410f)
                quadTo(337.25f, 410f, 328.63f, 418.62f)
                quadTo(320f, 427.25f, 320f, 440f)
                lineTo(320f, 570f)
                quadTo(320f, 582.75f, 328.68f, 591.37f)
                quadTo(337.35f, 600f, 350.18f, 600f)
                quadTo(363f, 600f, 371.5f, 591.37f)
                quadTo(380f, 582.75f, 380f, 570f)
                lineTo(380f, 470f)
                close()
                moveTo(479.95f, 883f)
                quadTo(468f, 883f, 456.5f, 879f)
                quadTo(445f, 875f, 437f, 867f)
                lineTo(93f, 523f)
                quadTo(85f, 515f, 81f, 503.45f)
                quadTo(77f, 491.9f, 77f, 479.95f)
                quadTo(77f, 468f, 81f, 456.5f)
                quadTo(85f, 445f, 93f, 437f)
                lineTo(437f, 93f)
                quadTo(445f, 85f, 456.55f, 81f)
                quadTo(468.1f, 77f, 480.05f, 77f)
                quadTo(492f, 77f, 503.5f, 81f)
                quadTo(515f, 85f, 523f, 93f)
                lineTo(867f, 437f)
                quadTo(875f, 445f, 879f, 456.55f)
                quadTo(883f, 468.1f, 883f, 480.05f)
                quadTo(883f, 492f, 879f, 503.5f)
                quadTo(875f, 515f, 867f, 523f)
                lineTo(523f, 867f)
                quadTo(515f, 875f, 503.45f, 879f)
                quadTo(491.9f, 883f, 479.95f, 883f)
                close()
                moveTo(308f, 652f)
                lineTo(480f, 824f)
                lineTo(824f, 480f)
                lineTo(480f, 136f)
                lineTo(136f, 480f)
                lineTo(308f, 652f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _Directions!!
    }

@Suppress("ObjectPropertyName")
private var _Directions: ImageVector? = null
