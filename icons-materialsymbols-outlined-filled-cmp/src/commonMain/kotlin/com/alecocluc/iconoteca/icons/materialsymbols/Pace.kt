package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Pace: ImageVector
    get() {
        if (_Pace != null) {
            return _Pace!!
        }
        _Pace = ImageVector.Builder(
            name = "Pace",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 880f)
                quadTo(398f, 880f, 325f, 848.5f)
                quadTo(252f, 817f, 197.5f, 762.5f)
                quadTo(143f, 708f, 111.5f, 635f)
                quadTo(80f, 562f, 80f, 480f)
                quadTo(80f, 397f, 111.5f, 324f)
                quadTo(143f, 251f, 197.5f, 197f)
                quadTo(252f, 143f, 325f, 111.5f)
                quadTo(398f, 80f, 480f, 80f)
                quadTo(563f, 80f, 636f, 111.5f)
                quadTo(709f, 143f, 763f, 197f)
                quadTo(817f, 251f, 848.5f, 324f)
                quadTo(880f, 397f, 880f, 480f)
                quadTo(880f, 509f, 876f, 538f)
                quadTo(872f, 567f, 864f, 594f)
                quadTo(853f, 583f, 839.5f, 575f)
                quadTo(826f, 567f, 810f, 563f)
                quadTo(815f, 543f, 817.5f, 522.5f)
                quadTo(820f, 502f, 820f, 480f)
                quadTo(820f, 338f, 721f, 239f)
                quadTo(622f, 140f, 480f, 140f)
                quadTo(339f, 140f, 239.5f, 239f)
                quadTo(140f, 338f, 140f, 480f)
                quadTo(140f, 621f, 239.5f, 720.5f)
                quadTo(339f, 820f, 480f, 820f)
                quadTo(538f, 820f, 590f, 801.5f)
                quadTo(642f, 783f, 685f, 751f)
                quadTo(695f, 763f, 707f, 773f)
                quadTo(719f, 783f, 733f, 789f)
                quadTo(681f, 832f, 616.5f, 856f)
                quadTo(552f, 880f, 480f, 880f)
                close()
                moveTo(751.5f, 707.5f)
                quadTo(740f, 696f, 740f, 679f)
                quadTo(740f, 662f, 751.5f, 650.5f)
                quadTo(763f, 639f, 780f, 639f)
                quadTo(797f, 639f, 808.5f, 650.5f)
                quadTo(820f, 662f, 820f, 679f)
                quadTo(820f, 696f, 808.5f, 707.5f)
                quadTo(797f, 719f, 780f, 719f)
                quadTo(763f, 719f, 751.5f, 707.5f)
                close()
                moveTo(627f, 673f)
                lineTo(453f, 492f)
                lineTo(453f, 267f)
                lineTo(513f, 267f)
                lineTo(513f, 468f)
                lineTo(672f, 628f)
                lineTo(627f, 673f)
                close()
            }
        }.build()
        return _Pace!!
    }

@Suppress("ObjectPropertyName")
private var _Pace: ImageVector? = null
