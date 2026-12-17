package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Rounded.Hourglass: ImageVector
    get() {
        if (_Hourglass != null) {
            return _Hourglass!!
        }
        _Hourglass = ImageVector.Builder(
            name = "Hourglass",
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
                quadTo(177.25f, 880f, 168.63f, 871.32f)
                quadTo(160f, 862.65f, 160f, 849.82f)
                quadTo(160f, 837f, 168.63f, 828.5f)
                quadTo(177.25f, 820f, 190f, 820f)
                lineTo(248f, 820f)
                lineTo(248f, 693f)
                quadTo(248f, 622f, 288f, 564f)
                quadTo(328f, 506f, 394f, 480f)
                quadTo(328f, 453f, 288f, 395f)
                quadTo(248f, 337f, 248f, 266f)
                lineTo(248f, 140f)
                lineTo(190f, 140f)
                quadTo(177.25f, 140f, 168.63f, 131.32f)
                quadTo(160f, 122.65f, 160f, 109.82f)
                quadTo(160f, 97f, 168.63f, 88.5f)
                quadTo(177.25f, 80f, 190f, 80f)
                lineTo(770f, 80f)
                quadTo(782.75f, 80f, 791.38f, 88.68f)
                quadTo(800f, 97.35f, 800f, 110.18f)
                quadTo(800f, 123f, 791.38f, 131.5f)
                quadTo(782.75f, 140f, 770f, 140f)
                lineTo(712f, 140f)
                lineTo(712f, 266f)
                quadTo(712f, 337f, 672f, 395f)
                quadTo(632f, 453f, 566f, 480f)
                quadTo(632f, 506f, 672f, 564f)
                quadTo(712f, 622f, 712f, 693f)
                lineTo(712f, 820f)
                lineTo(770f, 820f)
                quadTo(782.75f, 820f, 791.38f, 828.68f)
                quadTo(800f, 837.35f, 800f, 850.18f)
                quadTo(800f, 863f, 791.38f, 871.5f)
                quadTo(782.75f, 880f, 770f, 880f)
                lineTo(190f, 880f)
                close()
                moveTo(480f, 820f)
                close()
                moveTo(480f, 140f)
                close()
            }
        }.build()
        return _Hourglass!!
    }

@Suppress("ObjectPropertyName")
private var _Hourglass: ImageVector? = null
