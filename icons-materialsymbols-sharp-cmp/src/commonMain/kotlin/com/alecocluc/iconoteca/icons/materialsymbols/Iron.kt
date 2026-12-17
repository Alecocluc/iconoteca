package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Iron: ImageVector
    get() {
        if (_Iron != null) {
            return _Iron!!
        }
        _Iron = ImageVector.Builder(
            name = "Iron",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 720f)
                lineTo(80f, 600f)
                quadTo(80f, 534f, 127f, 487f)
                quadTo(174f, 440f, 240f, 440f)
                lineTo(620f, 440f)
                lineTo(620f, 340f)
                lineTo(341f, 340f)
                lineTo(341f, 390f)
                lineTo(280f, 390f)
                lineTo(280f, 280f)
                lineTo(680f, 280f)
                lineTo(680f, 570f)
                lineTo(740f, 570f)
                lineTo(740f, 240f)
                lineTo(880f, 240f)
                lineTo(880f, 300f)
                lineTo(800f, 300f)
                lineTo(800f, 630f)
                lineTo(680f, 630f)
                lineTo(680f, 720f)
                lineTo(80f, 720f)
                close()
                moveTo(140f, 660f)
                lineTo(620f, 660f)
                lineTo(620f, 500f)
                lineTo(240f, 500f)
                quadTo(198f, 500f, 169f, 529f)
                quadTo(140f, 558f, 140f, 600f)
                lineTo(140f, 660f)
                close()
                moveTo(620f, 660f)
                lineTo(620f, 500f)
                lineTo(620f, 660f)
                close()
            }
        }.build()
        return _Iron!!
    }

@Suppress("ObjectPropertyName")
private var _Iron: ImageVector? = null
