package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.UnfoldMoreDouble: ImageVector
    get() {
        if (_UnfoldMoreDouble != null) {
            return _UnfoldMoreDouble!!
        }
        _UnfoldMoreDouble = ImageVector.Builder(
            name = "UnfoldMoreDouble",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(480f, 960f)
                lineTo(312f, 791f)
                lineTo(354f, 749f)
                lineTo(481f, 875f)
                lineTo(608f, 748f)
                lineTo(650f, 790f)
                lineTo(480f, 960f)
                close()
                moveTo(480f, 760f)
                lineTo(312f, 591f)
                lineTo(354f, 549f)
                lineTo(481f, 675f)
                lineTo(608f, 548f)
                lineTo(650f, 590f)
                lineTo(480f, 760f)
                close()
                moveTo(354f, 412f)
                lineTo(311f, 370f)
                lineTo(481f, 200f)
                lineTo(650f, 369f)
                lineTo(607f, 412f)
                lineTo(480f, 286f)
                lineTo(354f, 412f)
                close()
                moveTo(354f, 212f)
                lineTo(311f, 170f)
                lineTo(481f, 0f)
                lineTo(650f, 169f)
                lineTo(607f, 212f)
                lineTo(480f, 86f)
                lineTo(354f, 212f)
                close()
            }
        }.build()
        return _UnfoldMoreDouble!!
    }

@Suppress("ObjectPropertyName")
private var _UnfoldMoreDouble: ImageVector? = null
