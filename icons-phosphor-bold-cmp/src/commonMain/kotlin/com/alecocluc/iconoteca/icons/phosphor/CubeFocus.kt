package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CubeFocus: ImageVector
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
                moveTo(196f, 157.43f)
                verticalLineTo(98.57f)
                arcToRelative(17f, 17f, 0f, false, false, -8.42f, -14.71f)
                lineTo(136.24f, 54.21f)
                arcToRelative(16.55f, 16.55f, 0f, false, false, -16.48f, 0f)
                lineTo(68.43f, 83.86f)
                arcTo(17f, 17f, 0f, false, false, 60f, 98.57f)
                verticalLineToRelative(58.86f)
                arcToRelative(17f, 17f, 0f, false, false, 8.42f, 14.71f)
                lineToRelative(51.34f, 29.65f)
                arcToRelative(16.53f, 16.53f, 0f, false, false, 16.48f, 0f)
                lineToRelative(51.33f, -29.65f)
                arcTo(17f, 17f, 0f, false, false, 196f, 157.43f)
                close()
                moveTo(128f, 77.17f)
                lineTo(160.59f, 96f)
                lineTo(128f, 114.81f)
                lineTo(95.41f, 96f)
                close()
                moveToRelative(-44f, 40f)
                lineToRelative(32f, 18.48f)
                verticalLineToRelative(36.3f)
                lineTo(84f, 153.42f)
                close()
                moveToRelative(56f, 54.78f)
                verticalLineTo(135.6f)
                lineToRelative(32f, -18.48f)
                verticalLineToRelative(36.3f)
                close()
                moveTo(236f, 48f)
                verticalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(60f)
                horizontalLineTo(184f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(40f)
                arcTo(12f, 12f, 0f, false, true, 236f, 48f)
                close()
                moveTo(84f, 208f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(32f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(168f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                verticalLineToRelative(28f)
                horizontalLineTo(72f)
                arcTo(12f, 12f, 0f, false, true, 84f, 208f)
                close()
                moveToRelative(152f, -40f)
                verticalLineToRelative(40f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(184f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(28f)
                verticalLineTo(168f)
                arcToRelative(12f, 12f, 0f, false, true, 24f, 0f)
                close()
                moveTo(20f, 88f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, true, 32f, 36f)
                horizontalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(44f)
                verticalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
            }
        }.build()
        return _CubeFocus!!
    }

@Suppress("ObjectPropertyName")
private var _CubeFocus: ImageVector? = null
