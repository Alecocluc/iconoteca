package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ShuffleSimple: ImageVector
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
                moveTo(212f, 48f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(57.66f)
                lineTo(153.46f, 108.2f)
                arcToRelative(4f, 4f, 0f, true, true, -5.66f, -5.66f)
                lineTo(198.34f, 52f)
                horizontalLineTo(168f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(40f)
                arcTo(4f, 4f, 0f, false, true, 212f, 48f)
                close()
                moveToRelative(-4f, 116f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(30.34f)
                lineTo(50.83f, 45.17f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 5.66f)
                lineTo(198.34f, 204f)
                horizontalLineTo(168f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(168f)
                arcTo(4f, 4f, 0f, false, false, 208f, 164f)
                close()
                moveTo(102.54f, 147.8f)
                lineTo(45.17f, 205.17f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 5.66f)
                lineToRelative(57.37f, -57.37f)
                arcToRelative(4f, 4f, 0f, true, false, -5.66f, -5.66f)
                close()
            }
        }.build()
        return _ShuffleSimple!!
    }

@Suppress("ObjectPropertyName")
private var _ShuffleSimple: ImageVector? = null
