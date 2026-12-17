package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Superscript: ImageVector
    get() {
        if (_Superscript != null) {
            return _Superscript!!
        }
        _Superscript = ImageVector.Builder(
            name = "Superscript",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(769f, 330f)
                lineTo(769f, 260f)
                quadTo(769f, 247f, 777.5f, 238.5f)
                quadTo(786f, 230f, 799f, 230f)
                lineTo(890f, 230f)
                lineTo(890f, 190f)
                lineTo(769f, 190f)
                lineTo(769f, 160f)
                lineTo(890f, 160f)
                quadTo(903f, 160f, 911.5f, 168.5f)
                quadTo(920f, 177f, 920f, 190f)
                lineTo(920f, 230f)
                quadTo(920f, 243f, 911.5f, 251.5f)
                quadTo(903f, 260f, 890f, 260f)
                lineTo(799f, 260f)
                lineTo(799f, 300f)
                lineTo(920f, 300f)
                lineTo(920f, 330f)
                lineTo(769f, 330f)
                close()
                moveTo(235f, 800f)
                lineTo(420f, 509f)
                lineTo(248f, 240f)
                lineTo(334f, 240f)
                lineTo(469f, 453f)
                lineTo(604f, 240f)
                lineTo(690f, 240f)
                lineTo(518f, 509f)
                lineTo(703f, 800f)
                lineTo(618f, 800f)
                lineTo(469f, 566f)
                lineTo(320f, 800f)
                lineTo(235f, 800f)
                close()
            }
        }.build()
        return _Superscript!!
    }

@Suppress("ObjectPropertyName")
private var _Superscript: ImageVector? = null
