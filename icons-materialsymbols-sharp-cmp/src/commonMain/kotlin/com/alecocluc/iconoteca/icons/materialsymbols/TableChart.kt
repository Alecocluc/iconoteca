package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Sharp.TableChart: ImageVector
    get() {
        if (_TableChart != null) {
            return _TableChart!!
        }
        _TableChart = ImageVector.Builder(
            name = "TableChart",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 839f)
                lineTo(120f, 120f)
                lineTo(840f, 120f)
                lineTo(840f, 839f)
                lineTo(120f, 839f)
                close()
                moveTo(180f, 321f)
                lineTo(780f, 321f)
                lineTo(780f, 180f)
                lineTo(180f, 180f)
                lineTo(180f, 321f)
                close()
                moveTo(180f, 779f)
                lineTo(310f, 779f)
                lineTo(310f, 381f)
                lineTo(180f, 381f)
                lineTo(180f, 779f)
                close()
                moveTo(650f, 779f)
                lineTo(780f, 779f)
                lineTo(780f, 381f)
                lineTo(650f, 381f)
                lineTo(650f, 779f)
                close()
                moveTo(370f, 779f)
                lineTo(590f, 779f)
                lineTo(590f, 381f)
                lineTo(370f, 381f)
                lineTo(370f, 779f)
                close()
            }
        }.build()
        return _TableChart!!
    }

@Suppress("ObjectPropertyName")
private var _TableChart: ImageVector? = null
