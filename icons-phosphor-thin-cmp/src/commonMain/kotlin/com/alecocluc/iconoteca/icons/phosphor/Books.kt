package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Books: ImageVector
    get() {
        if (_Books != null) {
            return _Books!!
        }
        _Books = ImageVector.Builder(
            name = "Books",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(104f, 36f)
                horizontalLineTo(56f)
                arcTo(12f, 12f, 0f, false, false, 44f, 48f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(48f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, false, 104f, 36f)
                close()
                moveTo(52f, 76f)
                horizontalLineToRelative(56f)
                verticalLineTo(180f)
                horizontalLineTo(52f)
                close()
                moveToRelative(4f, -32f)
                horizontalLineToRelative(48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(68f)
                horizontalLineTo(52f)
                verticalLineTo(48f)
                arcTo(4f, 4f, 0f, false, true, 56f, 44f)
                close()
                moveToRelative(48f, 168f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(188f)
                horizontalLineToRelative(56f)
                verticalLineToRelative(20f)
                arcTo(4f, 4f, 0f, false, true, 104f, 212f)
                close()
                moveToRelative(123.74f, -16.62f)
                lineTo(194.55f, 37.57f)
                arcToRelative(12f, 12f, 0f, false, false, -14.25f, -9.3f)
                lineTo(133.49f, 38.32f)
                arcToRelative(12.1f, 12.1f, 0f, false, false, -9.23f, 14.3f)
                lineToRelative(33.19f, 157.81f)
                arcToRelative(12f, 12f, 0f, false, false, 14.25f, 9.3f)
                lineToRelative(46.81f, -10.06f)
                horizontalLineToRelative(0f)
                arcTo(12.08f, 12.08f, 0f, false, false, 227.74f, 195.38f)
                close()
                moveToRelative(-83.21f, -85.27f)
                lineToRelative(54.63f, -11.73f)
                lineToRelative(15f, 71.07f)
                lineToRelative(-54.63f, 11.74f)
                close()
                moveToRelative(-6.64f, -31.56f)
                lineToRelative(54.64f, -11.74f)
                lineToRelative(5f, 23.74f)
                lineToRelative(-54.64f, 11.73f)
                close()
                moveToRelative(-2.71f, -32.4f)
                lineTo(182f, 36.09f)
                arcToRelative(4f, 4f, 0f, false, true, 0.84f, -0.09f)
                arcToRelative(3.94f, 3.94f, 0f, false, true, 2.14f, 0.64f)
                arcToRelative(4f, 4f, 0f, false, true, 1.76f, 2.58f)
                lineTo(190.88f, 59f)
                lineTo(136.24f, 70.72f)
                lineTo(132.09f, 51f)
                arcTo(4.07f, 4.07f, 0f, false, true, 135.18f, 46.15f)
                close()
                moveToRelative(81.65f, 155.7f)
                lineTo(170f, 211.91f)
                arcToRelative(4f, 4f, 0f, false, true, -3f, -0.55f)
                arcToRelative(4f, 4f, 0f, false, true, -1.76f, -2.58f)
                lineTo(161.12f, 189f)
                lineToRelative(54.64f, -11.73f)
                lineTo(219.91f, 197f)
                arcTo(4.07f, 4.07f, 0f, false, true, 216.83f, 201.85f)
                close()
            }
        }.build()
        return _Books!!
    }

@Suppress("ObjectPropertyName")
private var _Books: ImageVector? = null
