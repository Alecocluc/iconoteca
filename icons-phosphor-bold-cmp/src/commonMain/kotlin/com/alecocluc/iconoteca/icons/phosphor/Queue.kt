package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Queue: ImageVector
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
                moveTo(28f, 64f)
                arcTo(12f, 12f, 0f, false, true, 40f, 52f)
                horizontalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(40f)
                arcTo(12f, 12f, 0f, false, true, 28f, 64f)
                close()
                moveToRelative(104f, 52f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(92f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(0f, 64f)
                horizontalLineTo(40f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(92f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(120f, -20f)
                arcToRelative(12f, 12f, 0f, false, true, -5.64f, 10.18f)
                lineToRelative(-64f, 40f)
                arcTo(12f, 12f, 0f, false, true, 164f, 200f)
                verticalLineTo(120f)
                arcToRelative(12f, 12f, 0f, false, true, 18.36f, -10.18f)
                lineToRelative(64f, 40f)
                arcTo(12f, 12f, 0f, false, true, 252f, 160f)
                close()
                moveToRelative(-34.64f, 0f)
                lineTo(188f, 141.65f)
                verticalLineToRelative(36.7f)
                close()
            }
        }.build()
        return _Queue!!
    }

@Suppress("ObjectPropertyName")
private var _Queue: ImageVector? = null
