package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ArrowSquareOut: ImageVector
    get() {
        if (_ArrowSquareOut != null) {
            return _ArrowSquareOut!!
        }
        _ArrowSquareOut = ImageVector.Builder(
            name = "ArrowSquareOut",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 104f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(49.66f)
                lineToRelative(-73.16f, 73.17f)
                arcToRelative(4f, 4f, 0f, false, true, -5.66f, -5.66f)
                lineTo(206.34f, 44f)
                horizontalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(64f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveToRelative(-36f, 28f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(72f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(80f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(72f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 36f, 80f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(176f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(136f)
                arcTo(4f, 4f, 0f, false, false, 184f, 132f)
                close()
            }
        }.build()
        return _ArrowSquareOut!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSquareOut: ImageVector? = null
