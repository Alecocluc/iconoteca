package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Detective: ImageVector
    get() {
        if (_Detective != null) {
            return _Detective!!
        }
        _Detective = ImageVector.Builder(
            name = "Detective",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 120f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(8f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineTo(35.92f)
                lineToRelative(47.5f, -65.41f)
                arcToRelative(16f, 16f, 0f, false, true, 25.31f, -0.72f)
                lineToRelative(12.85f, 14.9f)
                lineToRelative(0.2f, 0.23f)
                arcToRelative(7.95f, 7.95f, 0f, false, false, 12.44f, 0f)
                lineToRelative(0.2f, -0.23f)
                lineToRelative(12.85f, -14.9f)
                arcToRelative(16f, 16f, 0f, false, true, 25.31f, 0.72f)
                lineTo(220.08f, 112f)
                horizontalLineTo(248f)
                arcTo(8f, 8f, 0f, false, true, 256f, 120f)
                close()
                moveToRelative(-76f, 24f)
                arcToRelative(36f, 36f, 0f, false, false, -35.77f, 32f)
                horizontalLineTo(111.77f)
                arcToRelative(36f, 36f, 0f, true, false, -1.83f, 16f)
                horizontalLineToRelative(36.12f)
                arcTo(36f, 36f, 0f, true, false, 180f, 144f)
                close()
            }
        }.build()
        return _Detective!!
    }

@Suppress("ObjectPropertyName")
private var _Detective: ImageVector? = null
