package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.ArrowSquareOut: ImageVector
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
                moveTo(192f, 136f)
                verticalLineToRelative(72f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(80f)
                arcTo(16f, 16f, 0f, false, true, 48f, 64f)
                horizontalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(48f)
                verticalLineTo(208f)
                horizontalLineTo(176f)
                verticalLineTo(136f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(32f, -96f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, false, -5.66f, 13.66f)
                lineTo(172.69f, 72f)
                lineToRelative(-42.35f, 42.34f)
                arcToRelative(8f, 8f, 0f, false, false, 11.32f, 11.32f)
                lineTo(184f, 83.31f)
                lineToRelative(26.34f, 26.35f)
                arcTo(8f, 8f, 0f, false, false, 224f, 104f)
                close()
            }
        }.build()
        return _ArrowSquareOut!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowSquareOut: ImageVector? = null
