package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ShutterSpeed: ImageVector
    get() {
        if (_ShutterSpeed != null) {
            return _ShutterSpeed!!
        }
        _ShutterSpeed = ImageVector.Builder(
            name = "ShutterSpeed",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(351f, 100f)
                lineTo(351f, 40f)
                lineTo(609f, 40f)
                lineTo(609f, 100f)
                lineTo(351f, 100f)
                close()
                moveTo(482f, 880f)
                quadTo(407f, 880f, 341f, 851.5f)
                quadTo(275f, 823f, 226f, 773.5f)
                quadTo(177f, 724f, 148.5f, 658f)
                quadTo(120f, 592f, 120f, 517f)
                quadTo(120f, 443f, 148.5f, 378f)
                quadTo(177f, 313f, 225.5f, 264.5f)
                quadTo(274f, 216f, 339.5f, 188f)
                quadTo(405f, 160f, 479f, 160f)
                quadTo(545f, 160f, 605.5f, 182.5f)
                quadTo(666f, 205f, 715f, 248f)
                lineTo(772f, 191f)
                lineTo(815f, 235f)
                lineTo(758f, 292f)
                quadTo(798f, 340f, 819f, 399f)
                quadTo(840f, 458f, 840f, 521f)
                quadTo(840f, 595f, 812f, 660.5f)
                quadTo(784f, 726f, 735.5f, 774.5f)
                quadTo(687f, 823f, 621.5f, 851.5f)
                quadTo(556f, 880f, 482f, 880f)
                close()
                moveTo(480f, 820f)
                quadTo(605f, 820f, 692.5f, 732.5f)
                quadTo(780f, 645f, 780f, 520f)
                quadTo(780f, 395f, 692.5f, 307.5f)
                quadTo(605f, 220f, 480f, 220f)
                quadTo(355f, 220f, 267.5f, 307.5f)
                quadTo(180f, 395f, 180f, 520f)
                quadTo(180f, 645f, 267.5f, 732.5f)
                quadTo(355f, 820f, 480f, 820f)
                close()
                moveTo(476f, 444f)
                lineTo(739f, 444f)
                quadTo(721f, 382f, 678.5f, 337f)
                quadTo(636f, 292f, 579f, 268f)
                lineTo(476f, 444f)
                close()
                moveTo(408f, 489f)
                lineTo(544f, 257f)
                quadTo(484f, 243f, 421f, 256f)
                quadTo(358f, 269f, 307f, 313f)
                lineTo(408f, 489f)
                close()
                moveTo(214f, 565f)
                lineTo(410f, 565f)
                lineTo(280f, 338f)
                quadTo(238f, 385f, 220.5f, 444.5f)
                quadTo(203f, 504f, 214f, 565f)
                close()
                moveTo(386f, 773f)
                lineTo(483f, 601f)
                lineTo(223f, 601f)
                quadTo(240f, 660f, 283.5f, 705.5f)
                quadTo(327f, 751f, 386f, 773f)
                close()
                moveTo(421f, 784f)
                quadTo(484f, 797f, 544.5f, 781.5f)
                quadTo(605f, 766f, 652f, 728f)
                lineTo(550f, 557f)
                lineTo(421f, 784f)
                close()
                moveTo(678f, 703f)
                quadTo(721f, 658f, 738.5f, 599f)
                quadTo(756f, 540f, 747f, 480f)
                lineTo(546f, 480f)
                lineTo(678f, 703f)
                close()
            }
        }.build()
        return _ShutterSpeed!!
    }

@Suppress("ObjectPropertyName")
private var _ShutterSpeed: ImageVector? = null
