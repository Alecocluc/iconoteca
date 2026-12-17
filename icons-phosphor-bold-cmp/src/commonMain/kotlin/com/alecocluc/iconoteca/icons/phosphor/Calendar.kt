package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Calendar: ImageVector
    get() {
        if (_Calendar != null) {
            return _Calendar!!
        }
        _Calendar = ImageVector.Builder(
            name = "Calendar",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 28f)
                horizontalLineTo(188f)
                verticalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(4f)
                horizontalLineTo(92f)
                verticalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(4f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 48f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 208f, 28f)
                close()
                moveTo(68f, 52f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                horizontalLineToRelative(72f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                horizontalLineToRelative(16f)
                verticalLineTo(76f)
                horizontalLineTo(52f)
                verticalLineTo(52f)
                close()
                moveTo(52f, 204f)
                verticalLineTo(100f)
                horizontalLineTo(204f)
                verticalLineTo(204f)
                close()
                moveToRelative(60f, -80f)
                verticalLineToRelative(56f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(143.32f)
                arcToRelative(12f, 12f, 0f, false, true, -9.37f, -22f)
                lineToRelative(16f, -8f)
                arcTo(12f, 12f, 0f, false, true, 112f, 124f)
                close()
                moveToRelative(61.49f, 33.88f)
                lineTo(163.9f, 168f)
                horizontalLineTo(168f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(136f)
                arcToRelative(12f, 12f, 0f, false, true, -8.71f, -20.25f)
                lineTo(155.45f, 142f)
                arcToRelative(4f, 4f, 0f, false, false, 0.55f, -2f)
                arcToRelative(4f, 4f, 0f, false, false, -7.47f, -2f)
                arcToRelative(12f, 12f, 0f, false, true, -20.78f, -12f)
                arcTo(28f, 28f, 0f, false, true, 180f, 140f)
                arcToRelative(27.77f, 27.77f, 0f, false, true, -5.64f, 16.86f)
                arcTo(10.63f, 10.63f, 0f, false, true, 173.49f, 157.88f)
                close()
            }
        }.build()
        return _Calendar!!
    }

@Suppress("ObjectPropertyName")
private var _Calendar: ImageVector? = null
