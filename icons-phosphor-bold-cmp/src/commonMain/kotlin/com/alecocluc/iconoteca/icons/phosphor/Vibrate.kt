package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Vibrate: ImageVector
    get() {
        if (_Vibrate != null) {
            return _Vibrate!!
        }
        _Vibrate = ImageVector.Builder(
            name = "Vibrate",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(164f, 28f)
                horizontalLineTo(92f)
                arcTo(28f, 28f, 0f, false, false, 64f, 56f)
                verticalLineTo(200f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, 28f)
                horizontalLineToRelative(72f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, -28f)
                verticalLineTo(56f)
                arcTo(28f, 28f, 0f, false, false, 164f, 28f)
                close()
                moveToRelative(4f, 172f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(92f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(72f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveToRelative(64f, -100f)
                verticalLineToRelative(56f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(100f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveTo(48f, 100f)
                verticalLineToRelative(56f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(100f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
            }
        }.build()
        return _Vibrate!!
    }

@Suppress("ObjectPropertyName")
private var _Vibrate: ImageVector? = null
