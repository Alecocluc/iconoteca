package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.Crop169: ImageVector
    get() {
        if (_Crop169 != null) {
            return _Crop169!!
        }
        _Crop169 = ImageVector.Builder(
            name = "Crop169",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(180f, 680f)
                quadTo(156f, 680f, 138f, 662f)
                quadTo(120f, 644f, 120f, 620f)
                lineTo(120f, 340f)
                quadTo(120f, 316f, 138f, 298f)
                quadTo(156f, 280f, 180f, 280f)
                lineTo(780f, 280f)
                quadTo(804f, 280f, 822f, 298f)
                quadTo(840f, 316f, 840f, 340f)
                lineTo(840f, 620f)
                quadTo(840f, 644f, 822f, 662f)
                quadTo(804f, 680f, 780f, 680f)
                lineTo(180f, 680f)
                close()
                moveTo(180f, 620f)
                lineTo(780f, 620f)
                lineTo(780f, 340f)
                lineTo(180f, 340f)
                lineTo(180f, 620f)
                close()
                moveTo(180f, 620f)
                lineTo(180f, 340f)
                lineTo(180f, 620f)
                close()
            }
        }.build()
        return _Crop169!!
    }

@Suppress("ObjectPropertyName")
private var _Crop169: ImageVector? = null
