package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.PageFooter: ImageVector
    get() {
        if (_PageFooter != null) {
            return _PageFooter!!
        }
        _PageFooter = ImageVector.Builder(
            name = "PageFooter",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 840f)
                lineTo(120f, 780f)
                lineTo(840f, 780f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(120f, 680f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 680f)
                lineTo(120f, 680f)
                close()
                moveTo(180f, 620f)
                lineTo(780f, 620f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 620f)
                close()
                moveTo(180f, 620f)
                lineTo(180f, 180f)
                lineTo(180f, 620f)
                close()
            }
        }.build()
        return _PageFooter!!
    }

@Suppress("ObjectPropertyName")
private var _PageFooter: ImageVector? = null
