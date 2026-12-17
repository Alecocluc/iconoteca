package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ShutterSpeed: ImageVector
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
                moveTo(480f, 520f)
                close()
                moveTo(476f, 444f)
                lineTo(770f, 444f)
                quadTo(750f, 376f, 705f, 322.5f)
                quadTo(660f, 269f, 594f, 242f)
                lineTo(476f, 444f)
                close()
                moveTo(408f, 489f)
                lineTo(560f, 230f)
                quadTo(489f, 212f, 418f, 225.5f)
                quadTo(347f, 239f, 292f, 287f)
                lineTo(408f, 489f)
                close()
                moveTo(184f, 565f)
                lineTo(410f, 565f)
                lineTo(264f, 311f)
                quadTo(216f, 363f, 194.5f, 429.5f)
                quadTo(173f, 496f, 184f, 565f)
                close()
                moveTo(370f, 800f)
                lineTo(483f, 601f)
                lineTo(192f, 601f)
                quadTo(212f, 669f, 258.5f, 721f)
                quadTo(305f, 773f, 370f, 800f)
                close()
                moveTo(406f, 810f)
                quadTo(475f, 827f, 543.5f, 813.5f)
                quadTo(612f, 800f, 668f, 756f)
                lineTo(550f, 557f)
                lineTo(406f, 810f)
                close()
                moveTo(695f, 731f)
                quadTo(741f, 679f, 764.5f, 614f)
                quadTo(788f, 549f, 777f, 480f)
                lineTo(546f, 480f)
                lineTo(695f, 731f)
                close()
            }
        }.build()
        return _ShutterSpeed!!
    }

@Suppress("ObjectPropertyName")
private var _ShutterSpeed: ImageVector? = null
