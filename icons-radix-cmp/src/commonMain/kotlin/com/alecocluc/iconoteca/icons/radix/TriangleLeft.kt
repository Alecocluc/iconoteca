package com.alecocluc.iconoteca.icons.radix

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Radix.TriangleLeft: ImageVector
    get() {
        if (_TriangleLeft != null) {
            return _TriangleLeft!!
        }
        _TriangleLeft = ImageVector.Builder(
            name = "TriangleLeft",
            defaultWidth = 15.dp,
            defaultHeight = 15.dp,
            viewportWidth = 15f,
            viewportHeight = 15f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 7.5f)
                lineTo(9f, 4f)
                lineTo(9f, 11f)
                lineTo(4.5f, 7.5f)
                close()
            }
        }.build()
        return _TriangleLeft!!
    }

@Suppress("ObjectPropertyName")
private var _TriangleLeft: ImageVector? = null
