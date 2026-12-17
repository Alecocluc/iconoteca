package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ViewStream: ImageVector
    get() {
        if (_ViewStream != null) {
            return _ViewStream!!
        }
        _ViewStream = ImageVector.Builder(
            name = "ViewStream",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(780f, 700f)
                lineTo(780f, 510f)
                lineTo(180f, 510f)
                lineTo(180f, 700f)
                lineTo(780f, 700f)
                close()
                moveTo(780f, 450f)
                lineTo(780f, 260f)
                lineTo(180f, 260f)
                lineTo(180f, 450f)
                lineTo(780f, 450f)
                close()
                moveTo(180f, 760f)
                quadTo(156f, 760f, 138f, 742f)
                quadTo(120f, 724f, 120f, 700f)
                lineTo(120f, 260f)
                quadTo(120f, 236f, 138f, 218f)
                quadTo(156f, 200f, 180f, 200f)
                lineTo(780f, 200f)
                quadTo(804f, 200f, 822f, 218f)
                quadTo(840f, 236f, 840f, 260f)
                lineTo(840f, 700f)
                quadTo(840f, 724f, 822f, 742f)
                quadTo(804f, 760f, 780f, 760f)
                lineTo(180f, 760f)
                close()
            }
        }.build()
        return _ViewStream!!
    }

@Suppress("ObjectPropertyName")
private var _ViewStream: ImageVector? = null
