package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Queue: ImageVector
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
                moveTo(34f, 64f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(40f)
                arcTo(6f, 6f, 0f, false, true, 34f, 64f)
                close()
                moveToRelative(102f, 58f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(96f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(0f, 64f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(96f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(110f, -26f)
                arcToRelative(6f, 6f, 0f, false, true, -2.82f, 5.09f)
                lineToRelative(-64f, 40f)
                arcTo(6f, 6f, 0f, false, true, 170f, 200f)
                verticalLineTo(120f)
                arcToRelative(6f, 6f, 0f, false, true, 9.18f, -5.09f)
                lineToRelative(64f, 40f)
                arcTo(6f, 6f, 0f, false, true, 246f, 160f)
                close()
                moveToRelative(-17.32f, 0f)
                lineTo(182f, 130.83f)
                verticalLineToRelative(58.34f)
                close()
            }
        }.build()
        return _Queue!!
    }

@Suppress("ObjectPropertyName")
private var _Queue: ImageVector? = null
