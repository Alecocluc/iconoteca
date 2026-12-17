package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Grading: ImageVector
    get() {
        if (_Grading != null) {
            return _Grading!!
        }
        _Grading = ImageVector.Builder(
            name = "Grading",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(660f, 840f)
                lineTo(555f, 734f)
                lineTo(598f, 692f)
                lineTo(661f, 755f)
                lineTo(799f, 616f)
                lineTo(842f, 658f)
                lineTo(660f, 840f)
                close()
                moveTo(120f, 840f)
                lineTo(120f, 780f)
                lineTo(480f, 780f)
                lineTo(480f, 840f)
                lineTo(120f, 840f)
                close()
                moveTo(120f, 675f)
                lineTo(120f, 615f)
                lineTo(480f, 615f)
                lineTo(480f, 675f)
                lineTo(120f, 675f)
                close()
                moveTo(120f, 510f)
                lineTo(120f, 450f)
                lineTo(840f, 450f)
                lineTo(840f, 510f)
                lineTo(120f, 510f)
                close()
                moveTo(120f, 345f)
                lineTo(120f, 285f)
                lineTo(840f, 285f)
                lineTo(840f, 345f)
                lineTo(120f, 345f)
                close()
                moveTo(120f, 180f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 180f)
                lineTo(120f, 180f)
                close()
            }
        }.build()
        return _Grading!!
    }

@Suppress("ObjectPropertyName")
private var _Grading: ImageVector? = null
