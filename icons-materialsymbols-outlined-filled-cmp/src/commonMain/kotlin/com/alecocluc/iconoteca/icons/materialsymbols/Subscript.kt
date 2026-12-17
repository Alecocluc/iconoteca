package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Subscript: ImageVector
    get() {
        if (_Subscript != null) {
            return _Subscript!!
        }
        _Subscript = ImageVector.Builder(
            name = "Subscript",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(769f, 800f)
                lineTo(769f, 730f)
                quadTo(769f, 717f, 777.5f, 708.5f)
                quadTo(786f, 700f, 799f, 700f)
                lineTo(890f, 700f)
                lineTo(890f, 660f)
                lineTo(769f, 660f)
                lineTo(769f, 630f)
                lineTo(890f, 630f)
                quadTo(903f, 630f, 911.5f, 638.5f)
                quadTo(920f, 647f, 920f, 660f)
                lineTo(920f, 700f)
                quadTo(920f, 713f, 911.5f, 721.5f)
                quadTo(903f, 730f, 890f, 730f)
                lineTo(799f, 730f)
                lineTo(799f, 770f)
                lineTo(920f, 770f)
                lineTo(920f, 800f)
                lineTo(769f, 800f)
                close()
                moveTo(235f, 720f)
                lineTo(420f, 429f)
                lineTo(248f, 160f)
                lineTo(334f, 160f)
                lineTo(469f, 373f)
                lineTo(604f, 160f)
                lineTo(690f, 160f)
                lineTo(518f, 429f)
                lineTo(703f, 720f)
                lineTo(618f, 720f)
                lineTo(469f, 486f)
                lineTo(320f, 720f)
                lineTo(235f, 720f)
                close()
            }
        }.build()
        return _Subscript!!
    }

@Suppress("ObjectPropertyName")
private var _Subscript: ImageVector? = null
