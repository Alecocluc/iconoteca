package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.Speed05: ImageVector
    get() {
        if (_Speed05 != null) {
            return _Speed05!!
        }
        _Speed05 = ImageVector.Builder(
            name = "Speed05",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(285f, 683f)
                lineTo(285f, 623f)
                lineTo(345f, 623f)
                lineTo(345f, 683f)
                lineTo(285f, 683f)
                close()
                moveTo(405f, 683f)
                lineTo(405f, 623f)
                lineTo(575f, 623f)
                lineTo(575f, 508f)
                lineTo(405f, 508f)
                lineTo(405f, 277f)
                lineTo(635f, 277f)
                lineTo(635f, 337f)
                lineTo(465f, 337f)
                lineTo(465f, 448f)
                lineTo(575f, 448f)
                quadTo(599f, 448f, 617f, 466f)
                quadTo(635f, 484f, 635f, 508f)
                lineTo(635f, 623f)
                quadTo(635f, 647f, 617f, 665f)
                quadTo(599f, 683f, 575f, 683f)
                lineTo(405f, 683f)
                close()
            }
        }.build()
        return _Speed05!!
    }

@Suppress("ObjectPropertyName")
private var _Speed05: ImageVector? = null
