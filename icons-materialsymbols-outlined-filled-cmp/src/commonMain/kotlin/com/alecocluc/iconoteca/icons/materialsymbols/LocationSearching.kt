package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.LocationSearching: ImageVector
    get() {
        if (_LocationSearching != null) {
            return _LocationSearching!!
        }
        _LocationSearching = ImageVector.Builder(
            name = "LocationSearching",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(450f, 920f)
                lineTo(450f, 845f)
                quadTo(313f, 831f, 222f, 740f)
                quadTo(131f, 649f, 117f, 512f)
                lineTo(42f, 512f)
                lineTo(42f, 452f)
                lineTo(117f, 452f)
                quadTo(131f, 315f, 222f, 224f)
                quadTo(313f, 133f, 450f, 119f)
                lineTo(450f, 44f)
                lineTo(510f, 44f)
                lineTo(510f, 119f)
                quadTo(647f, 133f, 738f, 224f)
                quadTo(829f, 315f, 843f, 452f)
                lineTo(918f, 452f)
                lineTo(918f, 512f)
                lineTo(843f, 512f)
                quadTo(829f, 649f, 738f, 740f)
                quadTo(647f, 831f, 510f, 845f)
                lineTo(510f, 920f)
                lineTo(450f, 920f)
                close()
                moveTo(694.5f, 696.5f)
                quadTo(784f, 607f, 784f, 482f)
                quadTo(784f, 357f, 694.5f, 267.5f)
                quadTo(605f, 178f, 480f, 178f)
                quadTo(355f, 178f, 265.5f, 267.5f)
                quadTo(176f, 357f, 176f, 482f)
                quadTo(176f, 607f, 265.5f, 696.5f)
                quadTo(355f, 786f, 480f, 786f)
                quadTo(605f, 786f, 694.5f, 696.5f)
                close()
            }
        }.build()
        return _LocationSearching!!
    }

@Suppress("ObjectPropertyName")
private var _LocationSearching: ImageVector? = null
