package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.RoundedFilled.Camping: ImageVector
    get() {
        if (_Camping != null) {
            return _Camping!!
        }
        _Camping = ImageVector.Builder(
            name = "Camping",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(80f, 850f)
                lineTo(80f, 717f)
                quadTo(80f, 707f, 83f, 698f)
                quadTo(86f, 689f, 92f, 681f)
                lineTo(443f, 206f)
                lineTo(394f, 141f)
                quadTo(392f, 138f, 399f, 126.5f)
                quadTo(406f, 115f, 412f, 105f)
                quadTo(418f, 95f, 418f, 90.5f)
                quadTo(418f, 86f, 401f, 98f)
                quadTo(411f, 90f, 423f, 92.5f)
                quadTo(435f, 95f, 443f, 105f)
                lineTo(480f, 156f)
                lineTo(518f, 104f)
                quadTo(526f, 94f, 538f, 92f)
                quadTo(550f, 90f, 560f, 98f)
                quadTo(570f, 106f, 572f, 118f)
                quadTo(574f, 130f, 566f, 140f)
                lineTo(518f, 206f)
                lineTo(868f, 681f)
                quadTo(874f, 689f, 877f, 698f)
                quadTo(880f, 707f, 880f, 717f)
                lineTo(880f, 850f)
                quadTo(880f, 863f, 871.5f, 871.5f)
                quadTo(863f, 880f, 850f, 880f)
                lineTo(110f, 880f)
                quadTo(97f, 880f, 88.5f, 871.5f)
                quadTo(80f, 863f, 80f, 850f)
                close()
                moveTo(322f, 820f)
                lineTo(638f, 820f)
                lineTo(480f, 599f)
                lineTo(322f, 820f)
                close()
            }
        }.build()
        return _Camping!!
    }

@Suppress("ObjectPropertyName")
private var _Camping: ImageVector? = null
