package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Bug: ImageVector
    get() {
        if (_Bug != null) {
            return _Bug!!
        }
        _Bug = ImageVector.Builder(
            name = "Bug",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(148f, 92f)
                arcToRelative(8f, 8f, 0f, true, true, 8f, 8f)
                arcTo(8f, 8f, 0f, false, true, 148f, 92f)
                close()
                moveToRelative(-48f, -8f)
                arcToRelative(8f, 8f, 0f, true, false, 8f, 8f)
                arcTo(8f, 8f, 0f, false, false, 100f, 84f)
                close()
                moveToRelative(144f, 44f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(212f)
                verticalLineToRelative(12f)
                arcToRelative(83.64f, 83.64f, 0f, false, true, -3.87f, 25.2f)
                lineToRelative(25.47f, 11.13f)
                arcTo(4f, 4f, 0f, false, true, 232f, 188f)
                arcToRelative(4.09f, 4.09f, 0f, false, true, -1.6f, -0.33f)
                lineToRelative(-25f, -10.95f)
                arcToRelative(84f, 84f, 0f, false, true, -154.72f, 0f)
                lineToRelative(-25f, 10.95f)
                arcTo(4.09f, 4.09f, 0f, false, true, 24f, 188f)
                arcToRelative(4f, 4f, 0f, false, true, -1.6f, -7.67f)
                lineTo(47.87f, 169.2f)
                arcTo(83.64f, 83.64f, 0f, false, true, 44f, 144f)
                verticalLineTo(132f)
                horizontalLineTo(16f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineTo(44f)
                verticalLineTo(112f)
                arcToRelative(83.64f, 83.64f, 0f, false, true, 3.87f, -25.2f)
                lineTo(22.4f, 75.67f)
                arcToRelative(4f, 4f, 0f, false, true, 3.2f, -7.34f)
                lineToRelative(25f, 11f)
                arcToRelative(84f, 84f, 0f, false, true, 154.72f, 0f)
                lineToRelative(25f, -11f)
                arcToRelative(4f, 4f, 0f, true, true, 3.2f, 7.34f)
                lineTo(208.13f, 86.8f)
                arcTo(83.64f, 83.64f, 0f, false, true, 212f, 112f)
                verticalLineToRelative(12f)
                horizontalLineToRelative(28f)
                arcTo(4f, 4f, 0f, false, true, 244f, 128f)
                close()
                moveTo(52f, 124f)
                horizontalLineTo(204f)
                verticalLineTo(112f)
                arcToRelative(76f, 76f, 0f, false, false, -152f, 0f)
                close()
                moveToRelative(72f, 95.89f)
                verticalLineTo(132f)
                horizontalLineTo(52f)
                verticalLineToRelative(12f)
                arcTo(76.09f, 76.09f, 0f, false, false, 124f, 219.89f)
                close()
                moveTo(204f, 132f)
                horizontalLineTo(132f)
                verticalLineToRelative(87.89f)
                arcTo(76.09f, 76.09f, 0f, false, false, 204f, 144f)
                close()
            }
        }.build()
        return _Bug!!
    }

@Suppress("ObjectPropertyName")
private var _Bug: ImageVector? = null
