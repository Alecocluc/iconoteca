package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Table: ImageVector
    get() {
        if (_Table != null) {
            return _Table!!
        }
        _Table = ImageVector.Builder(
            name = "Table",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 180f)
                quadTo(120f, 156f, 138f, 138f)
                quadTo(156f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804f, 120f, 822f, 138f)
                quadTo(840f, 156f, 840f, 180f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(450f, 590f)
                lineTo(180f, 590f)
                lineTo(180f, 780f)
                lineTo(450f, 780f)
                lineTo(450f, 590f)
                close()
                moveTo(510f, 590f)
                lineTo(510f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 590f)
                lineTo(510f, 590f)
                close()
                moveTo(450f, 530f)
                lineTo(450f, 340f)
                lineTo(180f, 340f)
                lineTo(180f, 530f)
                lineTo(450f, 530f)
                close()
                moveTo(510f, 530f)
                lineTo(780f, 530f)
                lineTo(780f, 340f)
                lineTo(510f, 340f)
                lineTo(510f, 530f)
                close()
                moveTo(180f, 280f)
                lineTo(780f, 280f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 280f)
                close()
            }
        }.build()
        return _Table!!
    }

@Suppress("ObjectPropertyName")
private var _Table: ImageVector? = null
