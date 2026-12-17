package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.ViewModule: ImageVector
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
                moveTo(621f, 465f)
                lineTo(621f, 200f)
                lineTo(840f, 200f)
                lineTo(840f, 465f)
                lineTo(621f, 465f)
                close()
                moveTo(371f, 465f)
                lineTo(371f, 200f)
                lineTo(590f, 200f)
                lineTo(590f, 465f)
                lineTo(371f, 465f)
                close()
                moveTo(120f, 465f)
                lineTo(120f, 200f)
                lineTo(339f, 200f)
                lineTo(339f, 465f)
                lineTo(120f, 465f)
                close()
                moveTo(120f, 760f)
                lineTo(120f, 495f)
                lineTo(339f, 495f)
                lineTo(339f, 760f)
                lineTo(120f, 760f)
                close()
                moveTo(371f, 760f)
                lineTo(371f, 495f)
                lineTo(590f, 495f)
                lineTo(590f, 760f)
                lineTo(371f, 760f)
                close()
                moveTo(621f, 760f)
                lineTo(621f, 495f)
                lineTo(840f, 495f)
                lineTo(840f, 760f)
                lineTo(621f, 760f)
                close()
            }
        }.build()
        return _ViewModule!!
    }

@Suppress("ObjectPropertyName")
private var _ViewModule: ImageVector? = null
