package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.UnfoldLessDouble: ImageVector
    get() {
        if (_UnfoldLessDouble != null) {
            return _UnfoldLessDouble!!
        }
        _UnfoldLessDouble = ImageVector.Builder(
            name = "UnfoldLessDouble",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(354f, 959f)
                lineTo(312f, 917f)
                lineTo(480f, 748f)
                lineTo(650f, 918f)
                lineTo(608f, 960f)
                lineTo(481f, 833f)
                lineTo(354f, 959f)
                close()
                moveTo(354f, 759f)
                lineTo(312f, 717f)
                lineTo(480f, 548f)
                lineTo(650f, 718f)
                lineTo(608f, 760f)
                lineTo(481f, 633f)
                lineTo(354f, 759f)
                close()
                moveTo(481f, 412f)
                lineTo(311f, 242f)
                lineTo(354f, 200f)
                lineTo(480f, 326f)
                lineTo(607f, 200f)
                lineTo(650f, 243f)
                lineTo(481f, 412f)
                close()
                moveTo(481f, 212f)
                lineTo(311f, 42f)
                lineTo(354f, 0f)
                lineTo(480f, 126f)
                lineTo(607f, 0f)
                lineTo(650f, 43f)
                lineTo(481f, 212f)
                close()
            }
        }.build()
        return _UnfoldLessDouble!!
    }

@Suppress("ObjectPropertyName")
private var _UnfoldLessDouble: ImageVector? = null
