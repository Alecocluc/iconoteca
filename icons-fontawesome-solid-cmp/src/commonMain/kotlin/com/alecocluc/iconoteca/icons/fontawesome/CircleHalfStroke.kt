package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CircleHalfStroke: ImageVector
    get() {
        if (_CircleHalfStroke != null) {
            return _CircleHalfStroke!!
        }
        _CircleHalfStroke = ImageVector.Builder(
            name = "CircleHalfStroke",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(448f, 256f)
                curveToRelative(0f, -106f, -86f, -192f, -192f, -192f)
                lineToRelative(0f, 384f)
                curveToRelative(106f, 0f, 192f, -86f, 192f, -192f)
                close()
                moveTo(0f, 256f)
                arcToRelative(256f, 256f, 0f, true, true, 512f, 0f)
                arcToRelative(256f, 256f, 0f, true, true, -512f, 0f)
                close()
            }
        }.build()
        return _CircleHalfStroke!!
    }

@Suppress("ObjectPropertyName")
private var _CircleHalfStroke: ImageVector? = null
