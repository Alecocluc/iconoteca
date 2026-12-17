package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Stool: ImageVector
    get() {
        if (_Stool != null) {
            return _Stool!!
        }
        _Stool = ImageVector.Builder(
            name = "Stool",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(204f, 64f)
                verticalLineTo(40f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineTo(72f)
                arcTo(20f, 20f, 0f, false, false, 52f, 40f)
                verticalLineTo(64f)
                arcTo(20f, 20f, 0f, false, false, 72f, 84f)
                horizontalLineToRelative(2f)
                lineTo(52.15f, 222.13f)
                arcToRelative(12f, 12f, 0f, true, false, 23.7f, 3.74f)
                lineTo(83.1f, 180f)
                horizontalLineToRelative(89.8f)
                lineToRelative(7.25f, 45.87f)
                arcToRelative(12f, 12f, 0f, true, false, 23.7f, -3.74f)
                lineTo(182f, 84f)
                horizontalLineToRelative(2f)
                arcTo(20f, 20f, 0f, false, false, 204f, 64f)
                close()
                moveTo(76f, 44f)
                horizontalLineTo(180f)
                verticalLineTo(60f)
                horizontalLineTo(76f)
                close()
                moveToRelative(93.11f, 112f)
                horizontalLineTo(86.89f)
                lineTo(98.25f, 84f)
                horizontalLineToRelative(59.5f)
                close()
            }
        }.build()
        return _Stool!!
    }

@Suppress("ObjectPropertyName")
private var _Stool: ImageVector? = null
