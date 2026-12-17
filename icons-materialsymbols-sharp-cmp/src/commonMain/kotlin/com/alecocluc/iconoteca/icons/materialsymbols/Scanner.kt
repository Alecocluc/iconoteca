package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.Scanner: ImageVector
    get() {
        if (_Scanner != null) {
            return _Scanner!!
        }
        _Scanner = ImageVector.Builder(
            name = "Scanner",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(751f, 500f)
                lineTo(146f, 260f)
                lineTo(168f, 200f)
                lineTo(840f, 467f)
                lineTo(840f, 800f)
                lineTo(120f, 800f)
                lineTo(120f, 500f)
                lineTo(751f, 500f)
                close()
                moveTo(780f, 740f)
                lineTo(780f, 560f)
                lineTo(180f, 560f)
                lineTo(180f, 740f)
                lineTo(780f, 740f)
                close()
                moveTo(380f, 680f)
                lineTo(720f, 680f)
                lineTo(720f, 620f)
                lineTo(380f, 620f)
                lineTo(380f, 680f)
                close()
                moveTo(180f, 740f)
                lineTo(180f, 560f)
                lineTo(180f, 740f)
                close()
                moveTo(240f, 680f)
                lineTo(300f, 680f)
                lineTo(300f, 620f)
                lineTo(240f, 620f)
                lineTo(240f, 680f)
                close()
            }
        }.build()
        return _Scanner!!
    }

@Suppress("ObjectPropertyName")
private var _Scanner: ImageVector? = null
