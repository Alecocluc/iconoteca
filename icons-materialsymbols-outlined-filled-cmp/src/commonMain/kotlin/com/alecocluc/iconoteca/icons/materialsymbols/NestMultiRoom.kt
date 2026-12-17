package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.NestMultiRoom: ImageVector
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
                moveTo(160f, 360f)
                lineTo(480f, 120f)
                lineTo(800f, 360f)
                lineTo(160f, 360f)
                close()
                moveTo(160f, 840f)
                lineTo(160f, 660f)
                lineTo(530f, 660f)
                lineTo(530f, 840f)
                lineTo(160f, 840f)
                close()
                moveTo(590f, 840f)
                lineTo(590f, 660f)
                lineTo(800f, 660f)
                lineTo(800f, 840f)
                lineTo(590f, 840f)
                close()
                moveTo(160f, 600f)
                lineTo(160f, 420f)
                lineTo(370f, 420f)
                lineTo(370f, 600f)
                lineTo(160f, 600f)
                close()
                moveTo(430f, 600f)
                lineTo(430f, 420f)
                lineTo(800f, 420f)
                lineTo(800f, 600f)
                lineTo(430f, 600f)
                close()
            }
        }.build()
        return _NestMultiRoom!!
    }

@Suppress("ObjectPropertyName")
private var _NestMultiRoom: ImageVector? = null
