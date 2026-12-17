package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.Outlined.EditAttributes: ImageVector
    get() {
        if (_EditAttributes != null) {
            return _EditAttributes!!
        }
        _EditAttributes = ImageVector.Builder(
            name = "EditAttributes",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(279f, 680f)
                quadTo(196f, 680f, 137.5f, 621.5f)
                quadTo(79f, 563f, 79f, 480f)
                quadTo(79f, 397f, 137.5f, 338.5f)
                quadTo(196f, 280f, 279f, 280f)
                lineTo(679f, 280f)
                quadTo(762f, 280f, 820.5f, 338.5f)
                quadTo(879f, 397f, 879f, 480f)
                quadTo(879f, 563f, 820.5f, 621.5f)
                quadTo(762f, 680f, 679f, 680f)
                lineTo(279f, 680f)
                close()
                moveTo(279f, 620f)
                lineTo(679f, 620f)
                quadTo(737.33f, 620f, 778.17f, 579.24f)
                quadTo(819f, 538.47f, 819f, 480.24f)
                quadTo(819f, 422f, 778.17f, 381f)
                quadTo(737.33f, 340f, 679f, 340f)
                lineTo(279f, 340f)
                quadTo(220.67f, 340f, 179.83f, 380.76f)
                quadTo(139f, 421.53f, 139f, 479.76f)
                quadTo(139f, 538f, 179.83f, 579f)
                quadTo(220.67f, 620f, 279f, 620f)
                close()
                moveTo(322.37f, 572f)
                lineTo(465f, 430f)
                lineTo(428f, 393f)
                lineTo(322f, 498f)
                lineTo(277f, 453f)
                lineTo(240f, 490f)
                lineTo(322.37f, 572f)
                close()
                moveTo(480f, 480f)
                close()
            }
        }.build()
        return _EditAttributes!!
    }

@Suppress("ObjectPropertyName")
private var _EditAttributes: ImageVector? = null
