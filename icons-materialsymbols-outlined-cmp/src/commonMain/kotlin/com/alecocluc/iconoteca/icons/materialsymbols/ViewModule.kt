package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.ViewModule: ImageVector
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
                moveTo(121f, 700f)
                lineTo(121f, 260f)
                quadTo(121f, 235.25f, 138.63f, 217.62f)
                quadTo(156.25f, 200f, 181f, 200f)
                lineTo(780f, 200f)
                quadTo(804.75f, 200f, 822.38f, 217.62f)
                quadTo(840f, 235.25f, 840f, 260f)
                lineTo(840f, 700f)
                quadTo(840f, 724.75f, 822.38f, 742.37f)
                quadTo(804.75f, 760f, 780f, 760f)
                lineTo(181f, 760f)
                quadTo(156.25f, 760f, 138.63f, 742.37f)
                quadTo(121f, 724.75f, 121f, 700f)
                close()
            }
        }.build()
        return _ViewModule!!
    }

@Suppress("ObjectPropertyName")
private var _ViewModule: ImageVector? = null
