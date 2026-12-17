package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.MountainFlag: ImageVector
    get() {
        if (_MountainFlag != null) {
            return _MountainFlag!!
        }
        _MountainFlag = ImageVector.Builder(
            name = "MountainFlag",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(327f, 515f)
                lineTo(402f, 565f)
                lineTo(466f, 533f)
                quadTo(472f, 530f, 479.5f, 530f)
                quadTo(487f, 530f, 493f, 533f)
                lineTo(557f, 566f)
                lineTo(632f, 516f)
                lineTo(585f, 420f)
                lineTo(374f, 420f)
                lineTo(327f, 515f)
                close()
                moveTo(177f, 820f)
                lineTo(783f, 820f)
                lineTo(659f, 570f)
                lineTo(577f, 625f)
                quadTo(570.4f, 630.14f, 562.7f, 630.57f)
                quadTo(555f, 631f, 547f, 627f)
                lineTo(480f, 594f)
                lineTo(413f, 627f)
                quadTo(405f, 631f, 397.5f, 630.5f)
                quadTo(390f, 630f, 383f, 625f)
                lineTo(300f, 569f)
                lineTo(177f, 820f)
                close()
                moveTo(128f, 880f)
                quadTo(110.5f, 880f, 101.75f, 866f)
                quadTo(93f, 852f, 101f, 837f)
                lineTo(320f, 393f)
                quadTo(328f, 378f, 342.47f, 369f)
                quadTo(356.94f, 360f, 374f, 360f)
                lineTo(450f, 360f)
                lineTo(450f, 110f)
                quadTo(450f, 97.25f, 458.63f, 88.62f)
                quadTo(467.25f, 80f, 480f, 80f)
                lineTo(680f, 80f)
                quadTo(688.13f, 80f, 692.57f, 87f)
                quadTo(697f, 94f, 693f, 102f)
                lineTo(672f, 143f)
                quadTo(670f, 146f, 670f, 150f)
                quadTo(670f, 154f, 672f, 157f)
                lineTo(693f, 198f)
                quadTo(697f, 206f, 692.57f, 213f)
                quadTo(688.13f, 220f, 680f, 220f)
                lineTo(510f, 220f)
                lineTo(510f, 360f)
                lineTo(583f, 360f)
                quadTo(599.93f, 360f, 613.92f, 369f)
                quadTo(627.9f, 378f, 636f, 393f)
                lineTo(858f, 837f)
                quadTo(866f, 852f, 857.25f, 866f)
                quadTo(848.5f, 880f, 831f, 880f)
                lineTo(128f, 880f)
                close()
                moveTo(480f, 594f)
                close()
            }
        }.build()
        return _MountainFlag!!
    }

@Suppress("ObjectPropertyName")
private var _MountainFlag: ImageVector? = null
