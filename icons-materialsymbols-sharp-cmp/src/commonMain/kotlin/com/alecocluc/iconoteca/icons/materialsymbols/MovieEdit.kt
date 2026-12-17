package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.MovieEdit: ImageVector
    get() {
        if (_MovieEdit != null) {
            return _MovieEdit!!
        }
        _MovieEdit = ImageVector.Builder(
            name = "MovieEdit",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 740f)
                lineTo(140f, 372f)
                lineTo(140f, 740f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 160f)
                lineTo(140f, 160f)
                lineTo(214f, 312f)
                lineTo(344f, 312f)
                lineTo(270f, 160f)
                lineTo(359f, 160f)
                lineTo(433f, 312f)
                lineTo(563f, 312f)
                lineTo(489f, 160f)
                lineTo(578f, 160f)
                lineTo(652f, 312f)
                lineTo(782f, 312f)
                lineTo(708f, 160f)
                lineTo(880f, 160f)
                lineTo(880f, 314f)
                lineTo(822f, 372f)
                lineTo(140f, 372f)
                lineTo(140f, 740f)
                lineTo(500f, 740f)
                lineTo(500f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(560f, 840f)
                lineTo(560f, 717f)
                lineTo(823f, 455f)
                lineTo(945f, 577f)
                lineTo(683f, 840f)
                lineTo(560f, 840f)
                close()
                moveTo(860f, 577f)
                lineTo(823f, 540f)
                lineTo(860f, 577f)
                close()
                moveTo(620f, 780f)
                lineTo(658f, 780f)
                lineTo(779f, 658f)
                lineTo(761f, 639f)
                lineTo(742f, 621f)
                lineTo(620f, 742f)
                lineTo(620f, 780f)
                close()
                moveTo(761f, 639f)
                lineTo(742f, 621f)
                lineTo(779f, 658f)
                lineTo(761f, 639f)
                close()
            }
        }.build()
        return _MovieEdit!!
    }

@Suppress("ObjectPropertyName")
private var _MovieEdit: ImageVector? = null
