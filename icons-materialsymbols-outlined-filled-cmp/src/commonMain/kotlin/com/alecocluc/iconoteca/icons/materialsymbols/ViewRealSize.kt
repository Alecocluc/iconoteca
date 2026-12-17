package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.ViewRealSize: ImageVector
    get() {
        if (_ViewRealSize != null) {
            return _ViewRealSize!!
        }
        _ViewRealSize = ImageVector.Builder(
            name = "ViewRealSize",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(284f, 680f)
                lineTo(284f, 340f)
                lineTo(200f, 340f)
                lineTo(200f, 280f)
                lineTo(344f, 280f)
                lineTo(344f, 680f)
                lineTo(284f, 680f)
                close()
                moveTo(451f, 680f)
                lineTo(451f, 620f)
                lineTo(511f, 620f)
                lineTo(511f, 680f)
                lineTo(451f, 680f)
                close()
                moveTo(660f, 680f)
                lineTo(660f, 340f)
                lineTo(576f, 340f)
                lineTo(576f, 280f)
                lineTo(720f, 280f)
                lineTo(720f, 680f)
                lineTo(660f, 680f)
                close()
                moveTo(451f, 510f)
                lineTo(451f, 450f)
                lineTo(511f, 450f)
                lineTo(511f, 510f)
                lineTo(451f, 510f)
                close()
            }
        }.build()
        return _ViewRealSize!!
    }

@Suppress("ObjectPropertyName")
private var _ViewRealSize: ImageVector? = null
