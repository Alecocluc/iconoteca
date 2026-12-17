package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.HourglassBottom: ImageVector
    get() {
        if (_HourglassBottom != null) {
            return _HourglassBottom!!
        }
        _HourglassBottom = ImageVector.Builder(
            name = "HourglassBottom",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(602f, 388f)
                quadTo(652f, 338f, 652f, 266f)
                lineTo(652f, 140f)
                lineTo(308f, 140f)
                lineTo(308f, 266f)
                quadTo(308f, 338f, 358f, 388f)
                quadTo(408f, 438f, 480f, 438f)
                quadTo(552f, 438f, 602f, 388f)
                close()
                moveTo(160f, 880f)
                lineTo(160f, 820f)
                lineTo(248f, 820f)
                lineTo(248f, 693f)
                quadTo(248f, 622f, 288f, 564f)
                quadTo(328f, 506f, 394f, 480f)
                quadTo(328f, 453f, 288f, 395f)
                quadTo(248f, 337f, 248f, 266f)
                lineTo(248f, 140f)
                lineTo(160f, 140f)
                lineTo(160f, 80f)
                lineTo(800f, 80f)
                lineTo(800f, 140f)
                lineTo(712f, 140f)
                lineTo(712f, 266f)
                quadTo(712f, 337f, 672f, 395f)
                quadTo(632f, 453f, 566f, 480f)
                quadTo(632f, 506f, 672f, 564f)
                quadTo(712f, 622f, 712f, 693f)
                lineTo(712f, 820f)
                lineTo(800f, 820f)
                lineTo(800f, 880f)
                lineTo(160f, 880f)
                close()
            }
        }.build()
        return _HourglassBottom!!
    }

@Suppress("ObjectPropertyName")
private var _HourglassBottom: ImageVector? = null
