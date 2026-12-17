package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Shapes: ImageVector
    get() {
        if (_Shapes != null) {
            return _Shapes!!
        }
        _Shapes = ImageVector.Builder(
            name = "Shapes",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(111.59f, 181.47f)
                arcTo(8f, 8f, 0f, false, true, 104f, 192f)
                horizontalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, true, -7.59f, -10.53f)
                lineToRelative(40f, -120f)
                arcToRelative(8f, 8f, 0f, false, true, 15.18f, 0f)
                close()
                moveTo(208f, 76f)
                arcToRelative(52f, 52f, 0f, true, false, -52f, 52f)
                arcTo(52.06f, 52.06f, 0f, false, false, 208f, 76f)
                close()
                moveToRelative(16f, 68f)
                horizontalLineTo(136f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(56f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(88f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(152f)
                arcTo(8f, 8f, 0f, false, false, 224f, 144f)
                close()
            }
        }.build()
        return _Shapes!!
    }

@Suppress("ObjectPropertyName")
private var _Shapes: ImageVector? = null
