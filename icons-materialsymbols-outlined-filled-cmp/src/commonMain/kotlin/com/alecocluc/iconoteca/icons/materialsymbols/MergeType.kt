package com.alecocluc.iconoteca.icons.materialsymbols

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialSymbols.OutlinedFilled.MergeType: ImageVector
    get() {
        if (_MergeType != null) {
            return _MergeType!!
        }
        _MergeType = ImageVector.Builder(
            name = "MergeType",
            defaultWidth = 960.dp,
            defaultHeight = 960.dp,
            viewportWidth = 960f,
            viewportHeight = 960f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(682f, 800f)
                lineTo(446f, 564f)
                lineTo(446f, 236f)
                lineTo(324f, 358f)
                lineTo(281f, 315f)
                lineTo(476f, 120f)
                lineTo(671f, 315f)
                lineTo(628f, 358f)
                lineTo(506f, 236f)
                lineTo(506f, 539f)
                lineTo(724f, 757f)
                lineTo(682f, 800f)
                close()
                moveTo(273f, 800f)
                lineTo(230f, 757f)
                lineTo(392f, 595f)
                lineTo(435f, 638f)
                lineTo(273f, 800f)
                close()
            }
        }.build()
        return _MergeType!!
    }

@Suppress("ObjectPropertyName")
private var _MergeType: ImageVector? = null
