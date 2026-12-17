package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.KidStar: ImageVector
    get() {
        if (_KidStar != null) {
            return _KidStar!!
        }
        _KidStar = ImageVector.Builder(
            name = "KidStar",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(307f, 259f)
                lineTo(480f, 34f)
                lineTo(653f, 259f)
                lineTo(923f, 350f)
                lineTo(753f, 593f)
                lineTo(759f, 863f)
                lineTo(480f, 785f)
                lineTo(201f, 863f)
                lineTo(207f, 592f)
                lineTo(38f, 350f)
                lineTo(307f, 259f)
                close()
            }
        }.build()
        return _KidStar!!
    }

@Suppress("ObjectPropertyName")
private var _KidStar: ImageVector? = null
