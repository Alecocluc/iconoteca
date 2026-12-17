package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.BreakingNews: ImageVector
    get() {
        if (_BreakingNews != null) {
            return _BreakingNews!!
        }
        _BreakingNews = ImageVector.Builder(
            name = "BreakingNews",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(231f, 678f)
                lineTo(291f, 678f)
                lineTo(291f, 618f)
                lineTo(231f, 618f)
                lineTo(231f, 678f)
                close()
                moveTo(231f, 508f)
                lineTo(291f, 508f)
                lineTo(291f, 277f)
                lineTo(231f, 277f)
                lineTo(231f, 508f)
                close()
                moveTo(450f, 683f)
                lineTo(729f, 683f)
                lineTo(729f, 623f)
                lineTo(450f, 623f)
                lineTo(450f, 683f)
                close()
                moveTo(450f, 508f)
                lineTo(729f, 508f)
                lineTo(729f, 448f)
                lineTo(450f, 448f)
                lineTo(450f, 508f)
                close()
                moveTo(450f, 337f)
                lineTo(729f, 337f)
                lineTo(729f, 277f)
                lineTo(450f, 277f)
                lineTo(450f, 337f)
                close()
                moveTo(72f, 840f)
                lineTo(72f, 120f)
                lineTo(888f, 120f)
                lineTo(888f, 840f)
                lineTo(72f, 840f)
                close()
                moveTo(132f, 780f)
                lineTo(828f, 780f)
                lineTo(828f, 180f)
                lineTo(132f, 180f)
                lineTo(132f, 780f)
                close()
                moveTo(132f, 780f)
                lineTo(132f, 180f)
                lineTo(132f, 780f)
                close()
            }
        }.build()
        return _BreakingNews!!
    }

@Suppress("ObjectPropertyName")
private var _BreakingNews: ImageVector? = null
