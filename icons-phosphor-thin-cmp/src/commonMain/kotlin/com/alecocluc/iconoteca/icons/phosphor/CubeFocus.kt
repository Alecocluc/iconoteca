package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.CubeFocus: ImageVector
    get() {
        if (_CubeFocus != null) {
            return _CubeFocus!!
        }
        _CubeFocus = ImageVector.Builder(
            name = "CubeFocus",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(188f, 157.43f)
                verticalLineTo(98.57f)
                arcToRelative(9f, 9f, 0f, false, false, -4.42f, -7.78f)
                lineTo(132.24f, 61.14f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, -8.48f, 0f)
                lineTo(72.43f, 90.79f)
                arcTo(9f, 9f, 0f, false, false, 68f, 98.57f)
                verticalLineToRelative(58.86f)
                arcToRelative(9f, 9f, 0f, false, false, 4.42f, 7.78f)
                lineToRelative(51.34f, 29.65f)
                arcToRelative(8.52f, 8.52f, 0f, false, false, 8.48f, 0f)
                lineToRelative(51.33f, -29.65f)
                arcTo(9f, 9f, 0f, false, false, 188f, 157.43f)
                close()
                moveTo(127.76f, 68.07f)
                arcToRelative(0.45f, 0.45f, 0f, false, true, 0.48f, 0f)
                lineTo(176.59f, 96f)
                lineTo(128f, 124.05f)
                lineTo(79.41f, 96f)
                close()
                moveTo(76.43f, 158.28f)
                arcToRelative(1f, 1f, 0f, false, true, -0.43f, -0.85f)
                verticalLineTo(103.26f)
                lineTo(124f, 131f)
                verticalLineToRelative(54.78f)
                close()
                moveToRelative(103.14f, 0f)
                lineTo(132f, 185.76f)
                verticalLineTo(131f)
                lineToRelative(48f, -27.72f)
                verticalLineToRelative(54.17f)
                arcTo(1f, 1f, 0f, false, true, 179.57f, 158.28f)
                close()
                moveTo(228f, 48f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(52f)
                horizontalLineTo(184f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(40f)
                arcTo(4f, 4f, 0f, false, true, 228f, 48f)
                close()
                moveTo(76f, 208f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(32f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(168f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(36f)
                horizontalLineTo(72f)
                arcTo(4f, 4f, 0f, false, true, 76f, 208f)
                close()
                moveToRelative(152f, -40f)
                verticalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(184f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(36f)
                verticalLineTo(168f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveTo(28f, 88f)
                verticalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(36f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
            }
        }.build()
        return _CubeFocus!!
    }

@Suppress("ObjectPropertyName")
private var _CubeFocus: ImageVector? = null
