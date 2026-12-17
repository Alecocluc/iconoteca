package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Queue: ImageVector
    get() {
        if (_Queue != null) {
            return _Queue!!
        }
        _Queue = ImageVector.Builder(
            name = "Queue",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 64f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(40f)
                arcTo(8f, 8f, 0f, false, true, 32f, 64f)
                close()
                moveToRelative(104f, 56f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(0f, 64f)
                horizontalLineTo(40f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(96f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(108.24f, -30.78f)
                lineToRelative(-64f, -40f)
                arcTo(8f, 8f, 0f, false, false, 168f, 120f)
                verticalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, false, 12.24f, 6.78f)
                lineToRelative(64f, -40f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -13.56f)
                close()
            }
        }.build()
        return _Queue!!
    }

@Suppress("ObjectPropertyName")
private var _Queue: ImageVector? = null
