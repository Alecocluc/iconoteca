package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.ShuffleSimple: ImageVector
    get() {
        if (_ShuffleSimple != null) {
            return _ShuffleSimple!!
        }
        _ShuffleSimple = ImageVector.Builder(
            name = "ShuffleSimple",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(214f, 48f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(62.48f)
                lineToRelative(-47.13f, 47.14f)
                arcToRelative(6f, 6f, 0f, false, true, -8.49f, -8.49f)
                lineTo(193.52f, 54f)
                horizontalLineTo(168f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(40f)
                arcTo(6f, 6f, 0f, false, true, 214f, 48f)
                close()
                moveToRelative(-6f, 114f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, 6f)
                verticalLineToRelative(25.52f)
                lineTo(52.24f, 43.76f)
                arcToRelative(6f, 6f, 0f, false, false, -8.48f, 8.48f)
                lineTo(193.52f, 202f)
                horizontalLineTo(168f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(40f)
                arcToRelative(6f, 6f, 0f, false, false, 6f, -6f)
                verticalLineTo(168f)
                arcTo(6f, 6f, 0f, false, false, 208f, 162f)
                close()
                moveTo(101.13f, 146.38f)
                lineTo(43.76f, 203.76f)
                arcToRelative(6f, 6f, 0f, true, false, 8.48f, 8.48f)
                lineToRelative(57.38f, -57.37f)
                arcToRelative(6f, 6f, 0f, false, false, -8.49f, -8.49f)
                close()
            }
        }.build()
        return _ShuffleSimple!!
    }

@Suppress("ObjectPropertyName")
private var _ShuffleSimple: ImageVector? = null
