package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.LocationSearching: ImageVector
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
                moveTo(450f, 890f)
                lineTo(450f, 845f)
                quadTo(313f, 831f, 222f, 740f)
                quadTo(131f, 649f, 117f, 512f)
                lineTo(72f, 512f)
                quadTo(59f, 512f, 50.5f, 503.5f)
                quadTo(42f, 495f, 42f, 482f)
                quadTo(42f, 469f, 50.5f, 460.5f)
                quadTo(59f, 452f, 72f, 452f)
                lineTo(117f, 452f)
                quadTo(131f, 315f, 222f, 224f)
                quadTo(313f, 133f, 450f, 119f)
                lineTo(450f, 74f)
                quadTo(450f, 61f, 458.5f, 52.5f)
                quadTo(467f, 44f, 480f, 44f)
                quadTo(493f, 44f, 501.5f, 52.5f)
                quadTo(510f, 61f, 510f, 74f)
                lineTo(510f, 119f)
                quadTo(647f, 133f, 738f, 224f)
                quadTo(829f, 315f, 843f, 452f)
                lineTo(888f, 452f)
                quadTo(901f, 452f, 909.5f, 460.5f)
                quadTo(918f, 469f, 918f, 482f)
                quadTo(918f, 495f, 909.5f, 503.5f)
                quadTo(901f, 512f, 888f, 512f)
                lineTo(843f, 512f)
                quadTo(829f, 649f, 738f, 740f)
                quadTo(647f, 831f, 510f, 845f)
                lineTo(510f, 890f)
                quadTo(510f, 903f, 501.5f, 911.5f)
                quadTo(493f, 920f, 480f, 920f)
                quadTo(467f, 920f, 458.5f, 911.5f)
                quadTo(450f, 903f, 450f, 890f)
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
