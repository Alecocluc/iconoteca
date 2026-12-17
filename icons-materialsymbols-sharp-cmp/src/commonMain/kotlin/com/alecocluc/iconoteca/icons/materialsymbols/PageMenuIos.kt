package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.PageMenuIos: ImageVector
    get() {
        if (_PageMenuIos != null) {
            return _PageMenuIos!!
        }
        _PageMenuIos = ImageVector.Builder(
            name = "PageMenuIos",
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
                lineTo(593f, 780f)
                lineTo(593f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(120f, 680f)
                lineTo(120f, 620f)
                lineTo(840f, 620f)
                lineTo(840f, 680f)
                lineTo(120f, 680f)
                close()
                moveTo(120f, 520f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 520f)
                lineTo(120f, 520f)
                close()
                moveTo(180f, 460f)
                lineTo(780f, 460f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 460f)
                close()
                moveTo(180f, 460f)
                lineTo(180f, 180f)
                lineTo(180f, 460f)
                close()
            }
        }.build()
        return _PageMenuIos!!
    }

@Suppress("ObjectPropertyName")
private var _PageMenuIos: ImageVector? = null
