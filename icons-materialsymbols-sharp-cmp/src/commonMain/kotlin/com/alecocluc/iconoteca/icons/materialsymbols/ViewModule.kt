package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.ViewModule: ImageVector
    get() {
        if (_ViewModule != null) {
            return _ViewModule!!
        }
        _ViewModule = ImageVector.Builder(
            name = "ViewModule",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(621f, 450f)
                lineTo(780f, 450f)
                lineTo(780f, 260f)
                lineTo(621f, 260f)
                lineTo(621f, 450f)
                close()
                moveTo(400f, 450f)
                lineTo(561f, 450f)
                lineTo(561f, 260f)
                lineTo(400f, 260f)
                lineTo(400f, 450f)
                close()
                moveTo(181f, 450f)
                lineTo(340f, 450f)
                lineTo(340f, 260f)
                lineTo(181f, 260f)
                lineTo(181f, 450f)
                close()
                moveTo(181f, 700f)
                lineTo(340f, 700f)
                lineTo(340f, 510f)
                lineTo(181f, 510f)
                lineTo(181f, 700f)
                close()
                moveTo(400f, 700f)
                lineTo(561f, 700f)
                lineTo(561f, 510f)
                lineTo(400f, 510f)
                lineTo(400f, 700f)
                close()
                moveTo(621f, 700f)
                lineTo(780f, 700f)
                lineTo(780f, 510f)
                lineTo(621f, 510f)
                lineTo(621f, 700f)
                close()
                moveTo(121f, 760f)
                lineTo(121f, 200f)
                lineTo(840f, 200f)
                lineTo(840f, 760f)
                lineTo(121f, 760f)
                close()
            }
        }.build()
        return _ViewModule!!
    }

@Suppress("ObjectPropertyName")
private var _ViewModule: ImageVector? = null
