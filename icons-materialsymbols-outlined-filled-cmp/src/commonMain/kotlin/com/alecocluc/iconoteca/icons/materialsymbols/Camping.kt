package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Camping: ImageVector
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
                moveTo(80f, 880f)
                lineTo(80f, 697f)
                lineTo(443f, 206f)
                lineTo(376f, 116f)
                lineTo(425f, 81f)
                lineTo(480f, 156f)
                lineTo(536f, 81f)
                lineTo(584f, 116f)
                lineTo(518f, 206f)
                lineTo(880f, 697f)
                lineTo(880f, 880f)
                lineTo(80f, 880f)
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
