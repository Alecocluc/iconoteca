package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.StackOverflowLogo: ImageVector
    get() {
        if (_StackOverflowLogo != null) {
            return _StackOverflowLogo!!
        }
        _StackOverflowLogo = ImageVector.Builder(
            name = "StackOverflowLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212f, 152.09f)
                verticalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(152.09f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineTo(212f)
                horizontalLineTo(204f)
                verticalLineTo(152.09f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(-124f, 28f)
                horizontalLineToRelative(80f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, -8f)
                horizontalLineTo(88f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                close()
                moveToRelative(5.92f, -52.86f)
                lineToRelative(77.27f, 20.67f)
                arcToRelative(3.72f, 3.72f, 0f, false, false, 1f, 0.14f)
                arcToRelative(4f, 4f, 0f, false, false, 1f, -7.85f)
                lineTo(96f, 119.47f)
                arcToRelative(4f, 4f, 0f, true, false, -2.07f, 7.72f)
                close()
                moveToRelative(19.41f, -49.54f)
                lineToRelative(69.28f, 39.95f)
                arcToRelative(4f, 4f, 0f, true, false, 4f, -6.92f)
                lineTo(117.33f, 70.73f)
                arcToRelative(4f, 4f, 0f, true, false, -4f, 6.92f)
                close()
                moveToRelative(88.16f, 13.66f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, -5.64f)
                lineToRelative(-56.57f, -56.5f)
                arcToRelative(4f, 4f, 0f, true, false, -5.66f, 5.65f)
                close()
            }
        }.build()
        return _StackOverflowLogo!!
    }

@Suppress("ObjectPropertyName")
private var _StackOverflowLogo: ImageVector? = null
