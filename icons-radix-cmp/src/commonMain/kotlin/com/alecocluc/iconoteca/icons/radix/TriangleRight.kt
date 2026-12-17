package com.alecocluc.iconoteca.icons.radix

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Radix.TriangleRight: ImageVector
    get() {
        if (_TriangleRight != null) {
            return _TriangleRight!!
        }
        _TriangleRight = ImageVector.Builder(
            name = "TriangleRight",
            defaultWidth = 15.dp,
            defaultHeight = 15.dp,
            viewportWidth = 15f,
            viewportHeight = 15f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 7.5f)
                lineTo(6f, 11f)
                lineTo(6f, 4f)
                lineTo(10.5f, 7.5f)
                close()
            }
        }.build()
        return _TriangleRight!!
    }

@Suppress("ObjectPropertyName")
private var _TriangleRight: ImageVector? = null
