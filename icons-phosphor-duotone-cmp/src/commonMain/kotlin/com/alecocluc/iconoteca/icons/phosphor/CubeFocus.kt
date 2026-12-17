package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.CubeFocus: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(184f, 98.57f)
                verticalLineToRelative(58.86f)
                arcToRelative(5f, 5f, 0f, false, true, -2.43f, 4.32f)
                lineTo(130.24f, 191.4f)
                arcToRelative(4.48f, 4.48f, 0f, false, true, -4.48f, 0f)
                lineTo(74.43f, 161.75f)
                arcTo(5f, 5f, 0f, false, true, 72f, 157.43f)
                verticalLineTo(98.57f)
                arcToRelative(5f, 5f, 0f, false, true, 2.43f, -4.32f)
                lineTo(125.76f, 64.6f)
                arcToRelative(4.48f, 4.48f, 0f, false, true, 4.48f, 0f)
                lineToRelative(51.33f, 29.65f)
                arcTo(5f, 5f, 0f, false, true, 184f, 98.57f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 157.43f)
                verticalLineTo(98.57f)
                arcToRelative(13f, 13f, 0f, false, false, -6.42f, -11.24f)
                lineTo(134.24f, 57.68f)
                arcToRelative(12.48f, 12.48f, 0f, false, false, -12.48f, 0f)
                lineTo(70.43f, 87.33f)
                arcTo(13f, 13f, 0f, false, false, 64f, 98.57f)
                verticalLineToRelative(58.86f)
                arcToRelative(13f, 13f, 0f, false, false, 6.42f, 11.24f)
                lineToRelative(51.34f, 29.65f)
                arcToRelative(12.49f, 12.49f, 0f, false, false, 12.48f, 0f)
                lineToRelative(51.33f, -29.65f)
                arcTo(13f, 13f, 0f, false, false, 192f, 157.43f)
                close()
                moveTo(128f, 72.55f)
                lineTo(168.59f, 96f)
                lineTo(128f, 119.43f)
                lineTo(87.41f, 96f)
                close()
                moveTo(80f, 110.19f)
                lineToRelative(40f, 23.1f)
                verticalLineToRelative(45.54f)
                lineToRelative(-40f, -23.1f)
                close()
                moveToRelative(56f, 68.64f)
                verticalLineTo(133.29f)
                lineToRelative(40f, -23.1f)
                verticalLineToRelative(45.54f)
                close()
                moveTo(232f, 48f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineTo(56f)
                horizontalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(40f)
                arcTo(8f, 8f, 0f, false, true, 232f, 48f)
                close()
                moveTo(80f, 208f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(32f)
                horizontalLineTo(72f)
                arcTo(8f, 8f, 0f, false, true, 80f, 208f)
                close()
                moveToRelative(152f, -40f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(32f)
                verticalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveTo(24f, 88f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(40f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
            }
        }.build()
        return _CubeFocus!!
    }

@Suppress("ObjectPropertyName")
private var _CubeFocus: ImageVector? = null
