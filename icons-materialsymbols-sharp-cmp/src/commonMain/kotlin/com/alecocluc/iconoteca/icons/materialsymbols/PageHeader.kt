package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.PageHeader: ImageVector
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
                moveTo(120f, 840f)
                lineTo(120f, 280f)
                lineTo(840f, 280f)
                lineTo(840f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(180f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 340f)
                lineTo(180f, 340f)
                lineTo(180f, 780f)
                close()
                moveTo(180f, 780f)
                lineTo(180f, 340f)
                lineTo(180f, 780f)
                close()
            }
        }.build()
        return _PageHeader!!
    }

@Suppress("ObjectPropertyName")
private var _PageHeader: ImageVector? = null
