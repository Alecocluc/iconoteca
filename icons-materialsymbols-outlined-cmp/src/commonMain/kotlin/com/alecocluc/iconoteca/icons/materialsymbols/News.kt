package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.News: ImageVector
    get() {
        if (_News != null) {
            return _News!!
        }
        _News = ImageVector.Builder(
            name = "News",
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
                lineTo(642f, 120f)
                lineTo(840f, 318f)
                lineTo(840f, 780f)
                quadTo(840f, 804f, 822f, 822f)
                quadTo(804f, 840f, 780f, 840f)
                lineTo(180f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 351.43f)
                lineTo(609f, 351.43f)
                lineTo(609f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                close()
                moveTo(279f, 669f)
                lineTo(681f, 669f)
                lineTo(681f, 609f)
                lineTo(279f, 609f)
                lineTo(279f, 669f)
                close()
                moveTo(279f, 351f)
                lineTo(480f, 351f)
                lineTo(480f, 291f)
                lineTo(279f, 291f)
                lineTo(279f, 351f)
                close()
                moveTo(279f, 510f)
                lineTo(681f, 510f)
                lineTo(681f, 450f)
                lineTo(279f, 450f)
                lineTo(279f, 510f)
                close()
                moveTo(180f, 180f)
                lineTo(180f, 351.43f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(180f, 180f)
                close()
            }
        }.build()
        return _News!!
    }

@Suppress("ObjectPropertyName")
private var _News: ImageVector? = null
