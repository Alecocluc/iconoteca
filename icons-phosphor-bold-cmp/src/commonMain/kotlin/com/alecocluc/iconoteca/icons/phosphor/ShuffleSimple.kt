package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ShuffleSimple: ImageVector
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
                moveTo(220f, 48f)
                verticalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(77f)
                lineTo(164.77f, 108.2f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                lineTo(179f, 60f)
                horizontalLineTo(168f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(40f)
                arcTo(12f, 12f, 0f, false, true, 220f, 48f)
                close()
                moveTo(208f, 156f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(11f)
                lineTo(56.49f, 39.51f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 17f)
                lineTo(179f, 196f)
                horizontalLineTo(168f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(168f)
                arcTo(12f, 12f, 0f, false, false, 208f, 156f)
                close()
                moveTo(91.23f, 147.8f)
                lineTo(39.51f, 199.51f)
                arcToRelative(12f, 12f, 0f, false, false, 17f, 17f)
                lineToRelative(51.71f, -51.72f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, -17f)
                close()
            }
        }.build()
        return _ShuffleSimple!!
    }

@Suppress("ObjectPropertyName")
private var _ShuffleSimple: ImageVector? = null
