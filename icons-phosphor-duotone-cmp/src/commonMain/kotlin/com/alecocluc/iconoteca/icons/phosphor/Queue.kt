package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Queue: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(240f, 160f)
                lineToRelative(-64f, 40f)
                verticalLineTo(120f)
                close()
            }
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
                moveToRelative(112f, -24f)
                arcToRelative(8f, 8f, 0f, false, true, -3.76f, 6.78f)
                lineToRelative(-64f, 40f)
                arcTo(8f, 8f, 0f, false, true, 168f, 200f)
                verticalLineTo(120f)
                arcToRelative(8f, 8f, 0f, false, true, 12.24f, -6.78f)
                lineToRelative(64f, 40f)
                arcTo(8f, 8f, 0f, false, true, 248f, 160f)
                close()
                moveToRelative(-23.09f, 0f)
                lineTo(184f, 134.43f)
                verticalLineToRelative(51.14f)
                close()
            }
        }.build()
        return _Queue!!
    }

@Suppress("ObjectPropertyName")
private var _Queue: ImageVector? = null
