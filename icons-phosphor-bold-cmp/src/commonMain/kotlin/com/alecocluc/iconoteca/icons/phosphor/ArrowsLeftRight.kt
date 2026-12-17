package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ArrowsLeftRight: ImageVector
    get() {
        if (_ArrowsLeftRight != null) {
            return _ArrowsLeftRight!!
        }
        _ArrowsLeftRight = ImageVector.Builder(
            name = "ArrowsLeftRight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216.49f, 184.49f)
                lineToRelative(-32f, 32f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineTo(179f, 188f)
                horizontalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(179f)
                lineToRelative(-11.52f, -11.51f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineToRelative(32f, 32f)
                arcTo(12f, 12f, 0f, false, true, 216.49f, 184.49f)
                close()
                moveToRelative(-145f, -64f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, -17f)
                lineTo(77f, 92f)
                horizontalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(77f)
                lineTo(88.49f, 56.49f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, -17f)
                lineToRelative(-32f, 32f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 17f)
                close()
            }
        }.build()
        return _ArrowsLeftRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowsLeftRight: ImageVector? = null
