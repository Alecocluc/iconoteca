package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.FlipCameraIos: ImageVector
    get() {
        if (_FlipCameraIos != null) {
            return _FlipCameraIos!!
        }
        _FlipCameraIos = ImageVector.Builder(
            name = "FlipCameraIos",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 840f)
                quadTo(116f, 840f, 98f, 822f)
                quadTo(80f, 804f, 80f, 780f)
                lineTo(80f, 267f)
                quadTo(80f, 244f, 98f, 225.5f)
                quadTo(116f, 207f, 140f, 207f)
                lineTo(287f, 207f)
                lineTo(360f, 120f)
                lineTo(600f, 120f)
                lineTo(673f, 207f)
                lineTo(820f, 207f)
                quadTo(843f, 207f, 861.5f, 225.5f)
                quadTo(880f, 244f, 880f, 267f)
                lineTo(880f, 780f)
                quadTo(880f, 804f, 861.5f, 822f)
                quadTo(843f, 840f, 820f, 840f)
                lineTo(140f, 840f)
                close()
                moveTo(480f, 727f)
                quadTo(565f, 727f, 622f, 662.5f)
                quadTo(679f, 598f, 684f, 510f)
                lineTo(726f, 556f)
                lineTo(755f, 520f)
                lineTo(658f, 430f)
                lineTo(568f, 520f)
                lineTo(597f, 556f)
                lineTo(634f, 519f)
                quadTo(627f, 584f, 585f, 630.5f)
                quadTo(543f, 677f, 480f, 677f)
                lineTo(453.5f, 677f)
                quadTo(441f, 677f, 428f, 672f)
                lineTo(390f, 703f)
                quadTo(412f, 713f, 434.5f, 720f)
                quadTo(457f, 727f, 480f, 727f)
                close()
                moveTo(302f, 617f)
                lineTo(392f, 527f)
                lineTo(363f, 491f)
                lineTo(326f, 528f)
                quadTo(333f, 463f, 375f, 416.5f)
                quadTo(417f, 370f, 480f, 370f)
                lineTo(506.5f, 370f)
                quadTo(519f, 370f, 532f, 375f)
                lineTo(570f, 344f)
                quadTo(548f, 334f, 525.5f, 327f)
                quadTo(503f, 320f, 480f, 320f)
                quadTo(395f, 320f, 338f, 384.5f)
                quadTo(281f, 449f, 276f, 537f)
                lineTo(234f, 491f)
                lineTo(205f, 527f)
                lineTo(302f, 617f)
                close()
            }
        }.build()
        return _FlipCameraIos!!
    }

@Suppress("ObjectPropertyName")
private var _FlipCameraIos: ImageVector? = null
