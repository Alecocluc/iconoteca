package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.RangeHood: ImageVector
    get() {
        if (_RangeHood != null) {
            return _RangeHood!!
        }
        _RangeHood = ImageVector.Builder(
            name = "RangeHood",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(108f, 492f)
                lineTo(280f, 320f)
                lineTo(280f, 120f)
                lineTo(680f, 120f)
                lineTo(680f, 320f)
                lineTo(851f, 492f)
                lineTo(108f, 492f)
                close()
                moveTo(80f, 800f)
                lineTo(80f, 552f)
                lineTo(880f, 552f)
                lineTo(880f, 800f)
                lineTo(80f, 800f)
                close()
                moveTo(400f, 666f)
                lineTo(560f, 666f)
                lineTo(560f, 626f)
                lineTo(400f, 626f)
                lineTo(400f, 666f)
                close()
            }
        }.build()
        return _RangeHood!!
    }

@Suppress("ObjectPropertyName")
private var _RangeHood: ImageVector? = null
