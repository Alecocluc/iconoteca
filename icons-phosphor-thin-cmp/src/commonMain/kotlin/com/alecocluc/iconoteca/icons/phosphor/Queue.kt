package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Queue: ImageVector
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
                moveTo(36f, 64f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(40f)
                arcTo(4f, 4f, 0f, false, true, 36f, 64f)
                close()
                moveToRelative(100f, 60f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(0f, 64f)
                horizontalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(96f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(108f, -28f)
                arcToRelative(4f, 4f, 0f, false, true, -1.88f, 3.39f)
                lineToRelative(-64f, 40f)
                arcTo(4f, 4f, 0f, false, true, 176f, 204f)
                arcToRelative(4.06f, 4.06f, 0f, false, true, -1.94f, -0.5f)
                arcTo(4f, 4f, 0f, false, true, 172f, 200f)
                verticalLineTo(120f)
                arcToRelative(4f, 4f, 0f, false, true, 6.12f, -3.39f)
                lineToRelative(64f, 40f)
                arcTo(4f, 4f, 0f, false, true, 244f, 160f)
                close()
                moveToRelative(-11.55f, 0f)
                lineTo(180f, 127.22f)
                verticalLineToRelative(65.56f)
                close()
            }
        }.build()
        return _Queue!!
    }

@Suppress("ObjectPropertyName")
private var _Queue: ImageVector? = null
