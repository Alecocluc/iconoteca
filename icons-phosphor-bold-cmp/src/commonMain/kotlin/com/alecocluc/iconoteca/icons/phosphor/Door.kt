package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Door: ImageVector
    get() {
        if (_Door != null) {
            return _Door!!
        }
        _Door = ImageVector.Builder(
            name = "Door",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(232f, 212f)
                horizontalLineTo(212f)
                verticalLineTo(40f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(64f)
                arcTo(20f, 20f, 0f, false, false, 44f, 40f)
                verticalLineTo(212f)
                horizontalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineTo(232f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(68f, 44f)
                horizontalLineTo(188f)
                verticalLineTo(212f)
                horizontalLineTo(68f)
                close()
                moveToRelative(104f, 88f)
                arcToRelative(16f, 16f, 0f, true, true, -16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 172f, 132f)
                close()
            }
        }.build()
        return _Door!!
    }

@Suppress("ObjectPropertyName")
private var _Door: ImageVector? = null
