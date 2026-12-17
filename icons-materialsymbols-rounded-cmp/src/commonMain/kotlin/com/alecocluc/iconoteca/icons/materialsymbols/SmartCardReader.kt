package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.SmartCardReader: ImageVector
    get() {
        if (_SmartCardReader != null) {
            return _SmartCardReader!!
        }
        _SmartCardReader = ImageVector.Builder(
            name = "SmartCardReader",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 850f)
                lineTo(80f, 760f)
                quadTo(80f, 735.25f, 97.63f, 717.62f)
                quadTo(115.25f, 700f, 140f, 700f)
                lineTo(820f, 700f)
                quadTo(844.75f, 700f, 862.38f, 717.62f)
                quadTo(880f, 735.25f, 880f, 760f)
                lineTo(880f, 850f)
                quadTo(880f, 862.75f, 871.38f, 871.37f)
                quadTo(862.75f, 880f, 850f, 880f)
                lineTo(110f, 880f)
                quadTo(97.25f, 880f, 88.63f, 871.37f)
                quadTo(80f, 862.75f, 80f, 850f)
                close()
                moveTo(140f, 820f)
                lineTo(820f, 820f)
                lineTo(820f, 760f)
                lineTo(140f, 760f)
                lineTo(140f, 820f)
                close()
                moveTo(203f, 590f)
                lineTo(203f, 140f)
                quadTo(203f, 116f, 221f, 98f)
                quadTo(239f, 80f, 263f, 80f)
                lineTo(697f, 80f)
                quadTo(721f, 80f, 739f, 98f)
                quadTo(757f, 116f, 757f, 140f)
                lineTo(757f, 590f)
                quadTo(757f, 602.75f, 748.32f, 611.37f)
                quadTo(739.65f, 620f, 726.82f, 620f)
                quadTo(714f, 620f, 705.5f, 611.37f)
                quadTo(697f, 602.75f, 697f, 590f)
                lineTo(697f, 140f)
                lineTo(263f, 140f)
                lineTo(263f, 590f)
                quadTo(263f, 602.75f, 254.32f, 611.37f)
                quadTo(245.65f, 620f, 232.82f, 620f)
                quadTo(220f, 620f, 211.5f, 611.37f)
                quadTo(203f, 602.75f, 203f, 590f)
                close()
                moveTo(430f, 340.5f)
                quadTo(425f, 312f, 411f, 286f)
                quadTo(400f, 268f, 383.19f, 256.5f)
                quadTo(366.39f, 245f, 345f, 245f)
                quadTo(335.57f, 245f, 329.29f, 251.68f)
                quadTo(323f, 258.35f, 323f, 268f)
                lineTo(323f, 527f)
                quadTo(323f, 536.65f, 329.52f, 543.32f)
                quadTo(336.03f, 550f, 346f, 550f)
                quadTo(366f, 550f, 383f, 538f)
                quadTo(400f, 526f, 411f, 509f)
                quadTo(425.22f, 484.07f, 430.11f, 455.3f)
                quadTo(435f, 426.53f, 435f, 397.77f)
                quadTo(435f, 369f, 430f, 340.5f)
                close()
                moveTo(565.8f, 469f)
                quadTo(595f, 469f, 616f, 448.2f)
                quadTo(637f, 427.41f, 637f, 398.2f)
                quadTo(637f, 369f, 616.2f, 348f)
                quadTo(595.41f, 327f, 566.2f, 327f)
                quadTo(537f, 327f, 516f, 347.8f)
                quadTo(495f, 368.59f, 495f, 397.8f)
                quadTo(495f, 427f, 515.8f, 448f)
                quadTo(536.59f, 469f, 565.8f, 469f)
                close()
                moveTo(480f, 820f)
                close()
                moveTo(480f, 380f)
                close()
            }
        }.build()
        return _SmartCardReader!!
    }

@Suppress("ObjectPropertyName")
private var _SmartCardReader: ImageVector? = null
