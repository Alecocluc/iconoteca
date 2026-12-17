package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.CombineColumns: ImageVector
    get() {
        if (_CombineColumns != null) {
            return _CombineColumns!!
        }
        _CombineColumns = ImageVector.Builder(
            name = "CombineColumns",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(370f, 480f)
                close()
                moveTo(590f, 480f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 120f)
                lineTo(450f, 120f)
                lineTo(450f, 313f)
                lineTo(390f, 313f)
                lineTo(390f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 780f)
                lineTo(390f, 780f)
                lineTo(390f, 647f)
                lineTo(450f, 647f)
                lineTo(450f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(510f, 840f)
                lineTo(510f, 647f)
                lineTo(570f, 647f)
                lineTo(570f, 780f)
                lineTo(780f, 780f)
                lineTo(780f, 180f)
                lineTo(570f, 180f)
                lineTo(570f, 313f)
                lineTo(510f, 313f)
                lineTo(510f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 840f)
                lineTo(510f, 840f)
                close()
                moveTo(450f, 590f)
                lineTo(450f, 510f)
                lineTo(370f, 510f)
                lineTo(370f, 450f)
                lineTo(450f, 450f)
                lineTo(450f, 370f)
                lineTo(510f, 370f)
                lineTo(510f, 450f)
                lineTo(590f, 450f)
                lineTo(590f, 510f)
                lineTo(510f, 510f)
                lineTo(510f, 590f)
                lineTo(450f, 590f)
                close()
            }
        }.build()
        return _CombineColumns!!
    }

@Suppress("ObjectPropertyName")
private var _CombineColumns: ImageVector? = null
