package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.HourglassEmpty: ImageVector
    get() {
        if (_HourglassEmpty != null) {
            return _HourglassEmpty!!
        }
        _HourglassEmpty = ImageVector.Builder(
            name = "HourglassEmpty",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(308f, 820f)
                lineTo(652f, 820f)
                lineTo(652f, 693f)
                quadTo(652f, 621f, 602f, 571.5f)
                quadTo(552f, 522f, 480f, 522f)
                quadTo(408f, 522f, 358f, 571.5f)
                quadTo(308f, 621f, 308f, 693f)
                lineTo(308f, 820f)
                close()
                moveTo(602f, 388f)
                quadTo(652f, 338f, 652f, 266f)
                lineTo(652f, 140f)
                lineTo(308f, 140f)
                lineTo(308f, 266f)
                quadTo(308f, 338f, 358f, 388f)
                quadTo(408f, 438f, 480f, 438f)
                quadTo(552f, 438f, 602f, 388f)
                close()
                moveTo(190f, 880f)
                quadTo(177f, 880f, 168.5f, 871.5f)
                quadTo(160f, 863f, 160f, 850f)
                quadTo(160f, 837f, 168.5f, 828.5f)
                quadTo(177f, 820f, 190f, 820f)
                lineTo(248f, 820f)
                lineTo(248f, 693f)
                quadTo(248f, 622f, 288f, 564f)
                quadTo(328f, 506f, 394f, 480f)
                quadTo(328f, 453f, 288f, 395f)
                quadTo(248f, 337f, 248f, 266f)
                lineTo(248f, 140f)
                lineTo(190f, 140f)
                quadTo(177f, 140f, 168.5f, 131.5f)
                quadTo(160f, 123f, 160f, 110f)
                quadTo(160f, 97f, 168.5f, 88.5f)
                quadTo(177f, 80f, 190f, 80f)
                lineTo(770f, 80f)
                quadTo(783f, 80f, 791.5f, 88.5f)
                quadTo(800f, 97f, 800f, 110f)
                quadTo(800f, 123f, 791.5f, 131.5f)
                quadTo(783f, 140f, 770f, 140f)
                lineTo(712f, 140f)
                lineTo(712f, 266f)
                quadTo(712f, 337f, 672f, 395f)
                quadTo(632f, 453f, 566f, 480f)
                quadTo(632f, 506f, 672f, 564f)
                quadTo(712f, 622f, 712f, 693f)
                lineTo(712f, 820f)
                lineTo(770f, 820f)
                quadTo(783f, 820f, 791.5f, 828.5f)
                quadTo(800f, 837f, 800f, 850f)
                quadTo(800f, 863f, 791.5f, 871.5f)
                quadTo(783f, 880f, 770f, 880f)
                lineTo(190f, 880f)
                close()
            }
        }.build()
        return _HourglassEmpty!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassEmpty: ImageVector? = null
