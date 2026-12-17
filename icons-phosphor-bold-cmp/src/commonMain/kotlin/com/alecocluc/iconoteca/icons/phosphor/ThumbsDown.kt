package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.ThumbsDown: ImageVector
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
                moveTo(243.78f, 156.53f)
                lineToRelative(-12f, -96f)
                arcTo(28f, 28f, 0f, false, false, 204f, 36f)
                horizontalLineTo(32f)
                arcTo(20f, 20f, 0f, false, false, 12f, 56f)
                verticalLineToRelative(88f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(72.58f)
                lineToRelative(36.69f, 73.37f)
                arcTo(12f, 12f, 0f, false, false, 120f, 244f)
                arcToRelative(44.05f, 44.05f, 0f, false, false, 44f, -44f)
                verticalLineTo(188f)
                horizontalLineToRelative(52f)
                arcToRelative(28f, 28f, 0f, false, false, 27.78f, -31.47f)
                close()
                moveTo(68f, 140f)
                horizontalLineTo(36f)
                verticalLineTo(60f)
                horizontalLineTo(68f)
                close()
                moveToRelative(151f, 22.65f)
                arcToRelative(4f, 4f, 0f, false, true, -3f, 1.35f)
                horizontalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(24f)
                arcToRelative(20f, 20f, 0f, false, true, -13.18f, 18.8f)
                lineTo(92f, 149.17f)
                verticalLineTo(60f)
                horizontalLineTo(204f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 3.5f)
                lineToRelative(12f, 96f)
                arcTo(4f, 4f, 0f, false, true, 219f, 162.65f)
                close()
            }
        }.build()
        return _ThumbsDown!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbsDown: ImageVector? = null
