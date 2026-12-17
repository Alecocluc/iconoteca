package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.HeadsetMic: ImageVector
    get() {
        if (_HeadsetMic != null) {
            return _HeadsetMic!!
        }
        _HeadsetMic = ImageVector.Builder(
            name = "HeadsetMic",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 806f)
                quadTo(156f, 806f, 138f, 788f)
                quadTo(120f, 770f, 120f, 746f)
                lineTo(120f, 442f)
                quadTo(120f, 367.27f, 148.5f, 301.12f)
                quadTo(177f, 234.97f, 226f, 185.49f)
                quadTo(275f, 136f, 341.2f, 107.5f)
                quadTo(407.41f, 79f, 482.2f, 79f)
                quadTo(557f, 79f, 622.5f, 107.5f)
                quadTo(688f, 136f, 736.05f, 185.49f)
                quadTo(784.1f, 234.97f, 812.05f, 301.12f)
                quadTo(840f, 367.27f, 840f, 442f)
                lineTo(840f, 860f)
                quadTo(840f, 884f, 822f, 902f)
                quadTo(804f, 920f, 780f, 920f)
                lineTo(512f, 920f)
                quadTo(499.25f, 920f, 490.63f, 911.32f)
                quadTo(482f, 902.65f, 482f, 889.82f)
                quadTo(482f, 877f, 490.63f, 868.5f)
                quadTo(499.25f, 860f, 512f, 860f)
                lineTo(780f, 860f)
                lineTo(780f, 806f)
                lineTo(692f, 806f)
                quadTo(667.25f, 806f, 649.63f, 788.37f)
                quadTo(632f, 770.75f, 632f, 746f)
                lineTo(632f, 570f)
                quadTo(632f, 545.25f, 649.63f, 527.62f)
                quadTo(667.25f, 510f, 692f, 510f)
                lineTo(780f, 510f)
                lineTo(780f, 442f)
                quadTo(780f, 318f, 693f, 228.5f)
                quadTo(606f, 139f, 482f, 139f)
                quadTo(358f, 139f, 269f, 228.5f)
                quadTo(180f, 318f, 180f, 442f)
                lineTo(180f, 510f)
                lineTo(268f, 510f)
                quadTo(292.75f, 510f, 310.38f, 527.62f)
                quadTo(328f, 545.25f, 328f, 570f)
                lineTo(328f, 746f)
                quadTo(328f, 770.75f, 310.38f, 788.37f)
                quadTo(292.75f, 806f, 268f, 806f)
                lineTo(180f, 806f)
                close()
                moveTo(180f, 746f)
                lineTo(268f, 746f)
                lineTo(268f, 570f)
                lineTo(180f, 570f)
                lineTo(180f, 746f)
                close()
                moveTo(692f, 746f)
                lineTo(780f, 746f)
                lineTo(780f, 570f)
                lineTo(692f, 570f)
                lineTo(692f, 746f)
                close()
                moveTo(180f, 570f)
                lineTo(268f, 570f)
                lineTo(180f, 570f)
                close()
                moveTo(692f, 570f)
                lineTo(780f, 570f)
                lineTo(692f, 570f)
                close()
            }
        }.build()
        return _HeadsetMic!!
    }

@Suppress("ObjectPropertyName")
private var _HeadsetMic: ImageVector? = null
