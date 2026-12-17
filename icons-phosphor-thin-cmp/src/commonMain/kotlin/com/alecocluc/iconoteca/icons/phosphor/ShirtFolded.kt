package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.ShirtFolded: ImageVector
    get() {
        if (_ShirtFolded != null) {
            return _ShirtFolded!!
        }
        _ShirtFolded = ImageVector.Builder(
            name = "ShirtFolded",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 52f)
                horizontalLineTo(177.66f)
                lineTo(162.83f, 37.17f)
                arcTo(4f, 4f, 0f, false, false, 160.39f, 36f)
                arcToRelative(2.13f, 2.13f, 0f, false, false, -0.39f, 0f)
                horizontalLineTo(96f)
                verticalLineToRelative(0f)
                arcToRelative(4f, 4f, 0f, false, false, -2.83f, 1.15f)
                lineTo(78.34f, 52f)
                horizontalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 44f, 64f)
                verticalLineTo(216f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(200f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(64f)
                arcTo(12f, 12f, 0f, false, false, 200f, 52f)
                close()
                moveToRelative(-28f, 5.66f)
                verticalLineTo(112f)
                arcToRelative(4f, 4f, 0f, false, true, -2.3f, 3.63f)
                arcToRelative(3.93f, 3.93f, 0f, false, true, -4.21f, -0.51f)
                lineToRelative(-32.2f, -27.82f)
                lineToRelative(27.33f, -41f)
                close()
                moveTo(128f, 80.79f)
                lineTo(103.47f, 44f)
                horizontalLineToRelative(49.06f)
                close()
                moveTo(95.38f, 46.28f)
                lineToRelative(27.33f, 41f)
                lineToRelative(-32.17f, 27.8f)
                arcTo(4f, 4f, 0f, false, true, 84f, 112f)
                verticalLineTo(57.66f)
                close()
                moveTo(52f, 216f)
                verticalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(76f)
                verticalLineToRelative(52f)
                arcToRelative(11.89f, 11.89f, 0f, false, false, 6.91f, 10.87f)
                arcTo(12.08f, 12.08f, 0f, false, false, 88f, 124f)
                arcToRelative(11.88f, 11.88f, 0f, false, false, 7.65f, -2.8f)
                lineToRelative(0.06f, 0f)
                lineTo(124f, 96.74f)
                verticalLineTo(220f)
                horizontalLineTo(56f)
                arcTo(4f, 4f, 0f, false, true, 52f, 216f)
                close()
                moveToRelative(152f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(132f)
                verticalLineTo(96.74f)
                lineToRelative(28.32f, 24.46f)
                arcTo(11.9f, 11.9f, 0f, false, false, 168f, 124f)
                arcToRelative(12.08f, 12.08f, 0f, false, false, 5.12f, -1.15f)
                arcTo(11.89f, 11.89f, 0f, false, false, 180f, 112f)
                verticalLineTo(60f)
                horizontalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
            }
        }.build()
        return _ShirtFolded!!
    }

@Suppress("ObjectPropertyName")
private var _ShirtFolded: ImageVector? = null
