package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.GridOn: ImageVector
    get() {
        if (_GridOn != null) {
            return _GridOn!!
        }
        _GridOn = ImageVector.Builder(
            name = "GridOn",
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
                moveTo(180f, 780f)
                lineTo(340f, 780f)
                lineTo(340f, 620f)
                lineTo(180f, 620f)
                lineTo(180f, 780f)
                close()
                moveTo(400f, 780f)
                lineTo(560f, 780f)
                lineTo(560f, 620f)
                lineTo(400f, 620f)
                lineTo(400f, 780f)
                close()
                moveTo(620f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 620f)
                lineTo(620f, 620f)
                lineTo(620f, 780f)
                close()
                moveTo(180f, 560f)
                lineTo(340f, 560f)
                lineTo(340f, 400f)
                lineTo(180f, 400f)
                lineTo(180f, 560f)
                close()
                moveTo(400f, 560f)
                lineTo(560f, 560f)
                lineTo(560f, 400f)
                lineTo(400f, 400f)
                lineTo(400f, 560f)
                close()
                moveTo(620f, 560f)
                lineTo(780f, 560f)
                lineTo(780f, 400f)
                lineTo(620f, 400f)
                lineTo(620f, 560f)
                close()
                moveTo(180f, 340f)
                lineTo(340f, 340f)
                lineTo(340f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 340f)
                close()
                moveTo(400f, 340f)
                lineTo(560f, 340f)
                lineTo(560f, 180f)
                lineTo(400f, 180f)
                lineTo(400f, 340f)
                close()
                moveTo(620f, 340f)
                lineTo(780f, 340f)
                lineTo(780f, 180f)
                lineTo(620f, 180f)
                lineTo(620f, 340f)
                close()
            }
        }.build()
        return _GridOn!!
    }

@Suppress("ObjectPropertyName")
private var _GridOn: ImageVector? = null
