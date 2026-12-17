package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TableRows: ImageVector
    get() {
        if (_TableRows != null) {
            return _TableRows!!
        }
        _TableRows = ImageVector.Builder(
            name = "TableRows",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(840f, 840f)
                lineTo(120f, 840f)
                lineTo(120f, 640f)
                lineTo(840f, 640f)
                lineTo(840f, 840f)
                close()
                moveTo(840f, 580f)
                lineTo(120f, 580f)
                lineTo(120f, 380f)
                lineTo(840f, 380f)
                lineTo(840f, 580f)
                close()
                moveTo(840f, 320f)
                lineTo(120f, 320f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 320f)
                close()
            }
        }.build()
        return _TableRows!!
    }

@Suppress("ObjectPropertyName")
private var _TableRows: ImageVector? = null
