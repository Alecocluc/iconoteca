package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.House: ImageVector
    get() {
        if (_House != null) {
            return _House!!
        }
        _House = ImageVector.Builder(
            name = "House",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 115.55f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(168f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(40f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(115.55f)
                arcToRelative(16f, 16f, 0f, false, true, 5.17f, -11.78f)
                lineToRelative(80f, -75.48f)
                lineToRelative(0.11f, -0.11f)
                arcToRelative(16f, 16f, 0f, false, true, 21.53f, 0f)
                arcToRelative(1.14f, 1.14f, 0f, false, false, 0.11f, 0.11f)
                lineToRelative(80f, 75.48f)
                arcTo(16f, 16f, 0f, false, true, 224f, 115.55f)
                close()
            }
        }.build()
        return _House!!
    }

@Suppress("ObjectPropertyName")
private var _House: ImageVector? = null
