package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Basketball: ImageVector
    get() {
        if (_Basketball != null) {
            return _Basketball!!
        }
        _Basketball = ImageVector.Builder(
            name = "Basketball",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(63.6f, 46.39f)
                arcToRelative(103.48f, 103.48f, 0f, false, true, 52f, -21.65f)
                arcToRelative(4f, 4f, 0f, false, true, 4.45f, 4f)
                verticalLineTo(120f)
                horizontalLineTo(95.7f)
                arcTo(103.77f, 103.77f, 0f, false, false, 63.38f, 52.44f)
                arcTo(4f, 4f, 0f, false, true, 63.6f, 46.39f)
                close()
                moveTo(46f, 64.07f)
                arcToRelative(103.51f, 103.51f, 0f, false, false, -21.29f, 51.46f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4.47f)
                horizontalLineTo(79.63f)
                arcTo(87.86f, 87.86f, 0f, false, false, 51.89f, 63.59f)
                arcTo(4f, 4f, 0f, false, false, 46f, 64.07f)
                close()
                moveTo(192.4f, 46.39f)
                arcToRelative(103.48f, 103.48f, 0f, false, false, -52f, -21.65f)
                arcToRelative(4f, 4f, 0f, false, false, -4.45f, 4f)
                verticalLineTo(120f)
                horizontalLineToRelative(24.3f)
                arcToRelative(103.77f, 103.77f, 0f, false, true, 32.32f, -67.56f)
                arcTo(4f, 4f, 0f, false, false, 192.4f, 46.39f)
                close()
                moveToRelative(38.86f, 69.14f)
                arcTo(103.51f, 103.51f, 0f, false, false, 210f, 64.07f)
                arcToRelative(4f, 4f, 0f, false, false, -5.86f, -0.48f)
                arcTo(87.86f, 87.86f, 0f, false, false, 176.37f, 120f)
                horizontalLineToRelative(50.91f)
                arcTo(4f, 4f, 0f, false, false, 231.26f, 115.53f)
                close()
                moveTo(24.74f, 140.47f)
                arcTo(103.51f, 103.51f, 0f, false, false, 46f, 191.93f)
                arcToRelative(4f, 4f, 0f, false, false, 5.86f, 0.48f)
                arcTo(87.86f, 87.86f, 0f, false, false, 79.63f, 136f)
                horizontalLineTo(28.72f)
                arcTo(4f, 4f, 0f, false, false, 24.74f, 140.47f)
                close()
                moveTo(210f, 191.93f)
                arcToRelative(103.51f, 103.51f, 0f, false, false, 21.29f, -51.46f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4.47f)
                horizontalLineTo(176.37f)
                arcToRelative(87.86f, 87.86f, 0f, false, false, 27.74f, 56.41f)
                arcTo(4f, 4f, 0f, false, false, 210f, 191.93f)
                close()
                moveTo(63.6f, 209.61f)
                arcToRelative(103.48f, 103.48f, 0f, false, false, 52f, 21.65f)
                arcToRelative(4f, 4f, 0f, false, false, 4.45f, -4f)
                verticalLineTo(136f)
                horizontalLineTo(95.7f)
                arcToRelative(103.77f, 103.77f, 0f, false, true, -32.32f, 67.56f)
                arcTo(4f, 4f, 0f, false, false, 63.6f, 209.61f)
                close()
                moveTo(160.3f, 136f)
                horizontalLineTo(136f)
                verticalLineToRelative(91.28f)
                arcToRelative(4f, 4f, 0f, false, false, 4.45f, 4f)
                arcToRelative(103.48f, 103.48f, 0f, false, false, 52f, -21.65f)
                arcToRelative(4f, 4f, 0f, false, false, 0.22f, -6.05f)
                arcTo(103.77f, 103.77f, 0f, false, true, 160.3f, 136f)
                close()
            }
        }.build()
        return _Basketball!!
    }

@Suppress("ObjectPropertyName")
private var _Basketball: ImageVector? = null
