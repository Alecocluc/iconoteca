package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.MovieEdit: ImageVector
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
                lineTo(820f, 160f)
                quadTo(844f, 160f, 862f, 178f)
                quadTo(880f, 196f, 880f, 220f)
                lineTo(880f, 315f)
                lineTo(500f, 692f)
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
                moveTo(823f, 616f)
                lineTo(860f, 577f)
                lineTo(823f, 540f)
                lineTo(785f, 578f)
                lineTo(823f, 616f)
                close()
            }
        }.build()
        return _MovieEdit!!
    }

@Suppress("ObjectPropertyName")
private var _MovieEdit: ImageVector? = null
