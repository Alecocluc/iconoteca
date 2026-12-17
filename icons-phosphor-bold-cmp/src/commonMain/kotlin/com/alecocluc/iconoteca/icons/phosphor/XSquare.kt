package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.XSquare: ImageVector
    get() {
        if (_XSquare != null) {
            return _XSquare!!
        }
        _XSquare = ImageVector.Builder(
            name = "XSquare",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 28f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 48f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 208f, 28f)
                close()
                moveToRelative(-4f, 176f)
                horizontalLineTo(52f)
                verticalLineTo(52f)
                horizontalLineTo(204f)
                close()
                moveTo(87.51f, 151.51f)
                lineTo(111f, 128f)
                lineTo(87.51f, 104.49f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, -17f)
                lineTo(128f, 111f)
                lineToRelative(23.51f, -23.52f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 17f)
                lineTo(145f, 128f)
                lineToRelative(23.52f, 23.51f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 17f)
                lineTo(128f, 145f)
                lineToRelative(-23.51f, 23.52f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, -17f)
                close()
            }
        }.build()
        return _XSquare!!
    }

@Suppress("ObjectPropertyName")
private var _XSquare: ImageVector? = null
