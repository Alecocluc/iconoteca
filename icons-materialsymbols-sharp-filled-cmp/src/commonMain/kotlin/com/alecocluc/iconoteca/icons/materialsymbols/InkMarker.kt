package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.SharpFilled.InkMarker: ImageVector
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
                lineTo(125f, 899f)
                lineTo(60f, 833f)
                lineTo(136f, 757f)
                lineTo(96f, 717f)
                lineTo(710f, 102f)
                lineTo(857f, 249f)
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
