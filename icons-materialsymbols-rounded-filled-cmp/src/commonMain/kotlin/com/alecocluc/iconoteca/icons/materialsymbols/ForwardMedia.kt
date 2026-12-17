package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.ForwardMedia: ImageVector
    get() {
        if (_ForwardMedia != null) {
            return _ForwardMedia!!
        }
        _ForwardMedia = ImageVector.Builder(
            name = "ForwardMedia",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                quadTo(405f, 880f, 339.5f, 851.5f)
                quadTo(274f, 823f, 225.5f, 774.5f)
                quadTo(177f, 726f, 148.5f, 660.5f)
                quadTo(120f, 595f, 120f, 520f)
                quadTo(120f, 445f, 148.5f, 379.5f)
                quadTo(177f, 314f, 225.5f, 265.5f)
                quadTo(274f, 217f, 339.5f, 188.5f)
                quadTo(405f, 160f, 480f, 160f)
                lineTo(503f, 160f)
                lineTo(445f, 102f)
                quadTo(437f, 94f, 437.5f, 81.5f)
                quadTo(438f, 69f, 446f, 61f)
                quadTo(454f, 53f, 466.5f, 53f)
                quadTo(479f, 53f, 487f, 61f)
                lineTo(592f, 167f)
                quadTo(601f, 176f, 601f, 188f)
                quadTo(601f, 200f, 592f, 209f)
                lineTo(487f, 314f)
                quadTo(478f, 323f, 465.5f, 323f)
                quadTo(453f, 323f, 445f, 314f)
                quadTo(436f, 305f, 436.5f, 293f)
                quadTo(437f, 281f, 446f, 272f)
                lineTo(498f, 220f)
                lineTo(475f, 220f)
                quadTo(351f, 220f, 265.5f, 307.5f)
                quadTo(180f, 395f, 180f, 520f)
                quadTo(180f, 645f, 267.5f, 732.5f)
                quadTo(355f, 820f, 480f, 820f)
                quadTo(596f, 820f, 682f, 742.5f)
                quadTo(768f, 665f, 779f, 550f)
                quadTo(781f, 537f, 789.5f, 528.5f)
                quadTo(798f, 520f, 810f, 520f)
                quadTo(823f, 520f, 831.5f, 529f)
                quadTo(840f, 538f, 839f, 550f)
                quadTo(828f, 691f, 724.5f, 785.5f)
                quadTo(621f, 880f, 480f, 880f)
                close()
            }
        }.build()
        return _ForwardMedia!!
    }

@Suppress("ObjectPropertyName")
private var _ForwardMedia: ImageVector? = null
