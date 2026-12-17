package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.NestMultiRoom: ImageVector
    get() {
        if (_NestMultiRoom != null) {
            return _NestMultiRoom!!
        }
        _NestMultiRoom = ImageVector.Builder(
            name = "NestMultiRoom",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(160f, 840f)
                lineTo(160f, 360f)
                lineTo(480f, 120f)
                lineTo(800f, 360f)
                lineTo(800f, 840f)
                lineTo(160f, 840f)
                close()
                moveTo(220f, 780f)
                lineTo(530f, 780f)
                lineTo(530f, 635f)
                lineTo(220f, 635f)
                lineTo(220f, 780f)
                close()
                moveTo(590f, 780f)
                lineTo(740f, 780f)
                lineTo(740f, 635f)
                lineTo(590f, 635f)
                lineTo(590f, 780f)
                close()
                moveTo(220f, 575f)
                lineTo(370f, 575f)
                lineTo(370f, 430f)
                lineTo(220f, 430f)
                lineTo(220f, 575f)
                close()
                moveTo(430f, 575f)
                lineTo(740f, 575f)
                lineTo(740f, 430f)
                lineTo(430f, 430f)
                lineTo(430f, 575f)
                close()
                moveTo(247f, 370f)
                lineTo(713f, 370f)
                lineTo(480f, 197f)
                lineTo(247f, 370f)
                close()
            }
        }.build()
        return _NestMultiRoom!!
    }

@Suppress("ObjectPropertyName")
private var _NestMultiRoom: ImageVector? = null
