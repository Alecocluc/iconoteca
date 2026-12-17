package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.PageHeader: ImageVector
    get() {
        if (_PageHeader != null) {
            return _PageHeader!!
        }
        _PageHeader = ImageVector.Builder(
            name = "PageHeader",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 180f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 180f)
                lineTo(120f, 180f)
                close()
                moveTo(780f, 280f)
                quadTo(804f, 280f, 822f, 298f)
                quadTo(840f, 316f, 840f, 340f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                quadTo(156f, 840f, 138f, 822f)
                quadTo(120f, 804f, 120f, 780f)
                lineTo(120f, 340f)
                quadTo(120f, 316f, 138f, 298f)
                quadTo(156f, 280f, 180f, 280f)
                lineTo(780f, 280f)
                close()
                moveTo(780f, 340f)
                lineTo(180f, 340f)
                lineTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 340f)
                close()
                moveTo(180f, 340f)
                lineTo(180f, 780f)
                lineTo(180f, 340f)
                close()
            }
        }.build()
        return _PageHeader!!
    }

@Suppress("ObjectPropertyName")
private var _PageHeader: ImageVector? = null
