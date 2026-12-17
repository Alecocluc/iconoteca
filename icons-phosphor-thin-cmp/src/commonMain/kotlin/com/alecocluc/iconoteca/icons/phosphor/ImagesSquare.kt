package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ImagesSquare: ImageVector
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
                moveTo(208f, 36f)
                horizontalLineTo(80f)
                arcTo(12f, 12f, 0f, false, false, 68f, 48f)
                verticalLineTo(68f)
                horizontalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 36f, 80f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(188f)
                horizontalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 208f, 36f)
                close()
                moveTo(76f, 48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(79f)
                lineToRelative(-23.51f, -23.52f)
                arcToRelative(12f, 12f, 0f, false, false, -17f, 0f)
                lineTo(95f, 180f)
                horizontalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                close()
                moveTo(180f, 208f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(68f)
                verticalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(180f)
                close()
                moveToRelative(28f, -28f)
                horizontalLineTo(106.34f)
                lineToRelative(70.83f, -70.83f)
                arcToRelative(4f, 4f, 0f, false, true, 5.66f, 0f)
                lineTo(212f, 138.34f)
                verticalLineTo(176f)
                arcTo(4f, 4f, 0f, false, true, 208f, 180f)
                close()
                moveToRelative(-88f, -72f)
                arcToRelative(20f, 20f, 0f, true, false, -20f, -20f)
                arcTo(20f, 20f, 0f, false, false, 120f, 108f)
                close()
                moveToRelative(0f, -32f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, 12f)
                arcTo(12f, 12f, 0f, false, true, 120f, 76f)
                close()
            }
        }.build()
        return _ImagesSquare!!
    }

@Suppress("ObjectPropertyName")
private var _ImagesSquare: ImageVector? = null
