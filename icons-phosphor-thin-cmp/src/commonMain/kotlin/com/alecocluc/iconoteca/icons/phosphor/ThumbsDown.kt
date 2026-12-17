package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ThumbsDown: ImageVector
    get() {
        if (_ThumbsDown != null) {
            return _ThumbsDown!!
        }
        _ThumbsDown = ImageVector.Builder(
            name = "ThumbsDown",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(235.85f, 157.52f)
                lineToRelative(-12f, -96f)
                arcTo(20f, 20f, 0f, false, false, 204f, 44f)
                horizontalLineTo(32f)
                arcTo(12f, 12f, 0f, false, false, 20f, 56f)
                verticalLineToRelative(88f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(77.53f)
                lineToRelative(38.89f, 77.79f)
                arcTo(4f, 4f, 0f, false, false, 120f, 236f)
                arcToRelative(36f, 36f, 0f, false, false, 36f, -36f)
                verticalLineTo(180f)
                horizontalLineToRelative(60f)
                arcToRelative(20f, 20f, 0f, false, false, 19.85f, -22.48f)
                close()
                moveTo(76f, 148f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(76f)
                close()
                moveToRelative(149f, 19.94f)
                arcToRelative(12f, 12f, 0f, false, true, -9f, 4.06f)
                horizontalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineToRelative(24f)
                arcToRelative(28f, 28f, 0f, false, true, -25.58f, 27.9f)
                lineTo(84f, 151.06f)
                verticalLineTo(52f)
                horizontalLineTo(204f)
                arcToRelative(12f, 12f, 0f, false, true, 11.91f, 10.51f)
                lineToRelative(12f, 96f)
                arcTo(12f, 12f, 0f, false, true, 225f, 167.94f)
                close()
            }
        }.build()
        return _ThumbsDown!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbsDown: ImageVector? = null
