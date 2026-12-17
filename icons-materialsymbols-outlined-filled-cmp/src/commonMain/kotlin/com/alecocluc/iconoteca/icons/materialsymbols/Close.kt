package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Close: ImageVector
    get() {
        if (_Close != null) {
            return _Close!!
        }
        _Close = ImageVector.Builder(
            name = "Close",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(249f, 753f)
                lineTo(207f, 711f)
                lineTo(438f, 480f)
                lineTo(207f, 249f)
                lineTo(249f, 207f)
                lineTo(480f, 438f)
                lineTo(711f, 207f)
                lineTo(753f, 249f)
                lineTo(522f, 480f)
                lineTo(753f, 711f)
                lineTo(711f, 753f)
                lineTo(480f, 522f)
                lineTo(249f, 753f)
                close()
            }
        }.build()
        return _Close!!
    }

@Suppress("ObjectPropertyName")
private var _Close: ImageVector? = null
