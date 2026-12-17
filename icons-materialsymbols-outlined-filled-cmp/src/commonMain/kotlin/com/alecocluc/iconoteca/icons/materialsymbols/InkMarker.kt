package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.InkMarker: ImageVector
    get() {
        if (_InkMarker != null) {
            return _InkMarker!!
        }
        _InkMarker = ImageVector.Builder(
            name = "InkMarker",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(241f, 863f)
                lineTo(201f, 823f)
                lineTo(159f, 865f)
                quadTo(145f, 879f, 125.5f, 879.5f)
                quadTo(106f, 880f, 92f, 866f)
                quadTo(78f, 852f, 79.5f, 832f)
                quadTo(81f, 812f, 94f, 799f)
                lineTo(136f, 757f)
                lineTo(96f, 717f)
                lineTo(683f, 130f)
                quadTo(694f, 119f, 710.5f, 119f)
                quadTo(727f, 119f, 738f, 130f)
                lineTo(829f, 221f)
                quadTo(840f, 232f, 840f, 248.5f)
                quadTo(840f, 265f, 829f, 276f)
                lineTo(241f, 863f)
                close()
                moveTo(435f, 463f)
                lineTo(181f, 717f)
                lineTo(241f, 777f)
                lineTo(495f, 523f)
                lineTo(435f, 463f)
                close()
            }
        }.build()
        return _InkMarker!!
    }

@Suppress("ObjectPropertyName")
private var _InkMarker: ImageVector? = null
