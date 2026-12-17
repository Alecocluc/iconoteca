package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ImagesSquare: ImageVector
    get() {
        if (_ImagesSquare != null) {
            return _ImagesSquare!!
        }
        _ImagesSquare = ImageVector.Builder(
            name = "ImagesSquare",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 28f)
                horizontalLineTo(88f)
                arcTo(20f, 20f, 0f, false, false, 68f, 48f)
                verticalLineTo(60f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 80f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(176f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(188f)
                horizontalLineToRelative(12f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 208f, 28f)
                close()
                moveTo(92f, 52f)
                horizontalLineTo(204f)
                verticalLineToRelative(59.72f)
                lineToRelative(-9.86f, -9.86f)
                arcToRelative(20f, 20f, 0f, false, false, -28.28f, 0f)
                lineTo(103.72f, 164f)
                horizontalLineTo(92f)
                close()
                moveToRelative(80f, 152f)
                horizontalLineTo(52f)
                verticalLineTo(84f)
                horizontalLineTo(68f)
                verticalLineToRelative(84f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineToRelative(84f)
                close()
                moveToRelative(-34.34f, -40f)
                lineTo(180f, 121.66f)
                lineToRelative(24f, 24f)
                verticalLineTo(164f)
                close()
                moveTo(108f, 88f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, 20f)
                arcTo(20f, 20f, 0f, false, true, 108f, 88f)
                close()
            }
        }.build()
        return _ImagesSquare!!
    }

@Suppress("ObjectPropertyName")
private var _ImagesSquare: ImageVector? = null
