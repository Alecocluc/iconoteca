package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.TableChart: ImageVector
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
                moveTo(120f, 321f)
                lineTo(120f, 180f)
                quadTo(120f, 155.25f, 137.63f, 137.62f)
                quadTo(155.25f, 120f, 180f, 120f)
                lineTo(780f, 120f)
                quadTo(804.75f, 120f, 822.38f, 137.62f)
                quadTo(840f, 155.25f, 840f, 180f)
                lineTo(840f, 321f)
                lineTo(120f, 321f)
                close()
                moveTo(180f, 839f)
                quadTo(155.25f, 839f, 137.63f, 821.37f)
                quadTo(120f, 803.75f, 120f, 779f)
                lineTo(120f, 381f)
                lineTo(310f, 381f)
                lineTo(310f, 839f)
                lineTo(180f, 839f)
                close()
                moveTo(650f, 839f)
                lineTo(650f, 381f)
                lineTo(840f, 381f)
                lineTo(840f, 779f)
                quadTo(840f, 803.75f, 822.38f, 821.37f)
                quadTo(804.75f, 839f, 780f, 839f)
                lineTo(650f, 839f)
                close()
                moveTo(370f, 839f)
                lineTo(370f, 381f)
                lineTo(590f, 381f)
                lineTo(590f, 839f)
                lineTo(370f, 839f)
                close()
            }
        }.build()
        return _TableChart!!
    }

@Suppress("ObjectPropertyName")
private var _TableChart: ImageVector? = null
