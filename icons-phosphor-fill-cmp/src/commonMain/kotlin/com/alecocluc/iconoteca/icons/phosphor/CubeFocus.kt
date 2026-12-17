package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.CubeFocus: ImageVector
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
                moveTo(178.59f, 90.22f)
                lineTo(128f, 119.43f)
                lineTo(77.41f, 90.22f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -6.93f)
                lineToRelative(44.35f, -25.61f)
                arcToRelative(12.48f, 12.48f, 0f, false, true, 12.48f, 0f)
                lineToRelative(44.35f, 25.61f)
                arcTo(4f, 4f, 0f, false, true, 178.59f, 90.22f)
                close()
                moveTo(64f, 107.88f)
                verticalLineToRelative(49.55f)
                arcToRelative(13f, 13f, 0f, false, false, 6.42f, 11.24f)
                lineTo(114f, 193.84f)
                arcToRelative(4f, 4f, 0f, false, false, 6f, -3.46f)
                verticalLineTo(133.29f)
                lineTo(70f, 104.42f)
                arcTo(4f, 4f, 0f, false, false, 64f, 107.88f)
                close()
                moveToRelative(128f, 49.55f)
                verticalLineTo(107.88f)
                arcToRelative(4f, 4f, 0f, false, false, -6f, -3.46f)
                lineToRelative(-50f, 28.87f)
                verticalLineToRelative(57.09f)
                arcToRelative(4f, 4f, 0f, false, false, 6f, 3.46f)
                lineToRelative(43.57f, -25.17f)
                arcTo(13f, 13f, 0f, false, false, 192f, 157.43f)
                close()
                moveTo(224f, 40f)
                horizontalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(32f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(48f)
                arcTo(8f, 8f, 0f, false, false, 224f, 40f)
                close()
                moveTo(72f, 200f)
                horizontalLineTo(40f)
                verticalLineTo(168f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(152f, -40f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineToRelative(32f)
                horizontalLineTo(184f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(168f)
                arcTo(8f, 8f, 0f, false, false, 224f, 160f)
                close()
                moveTo(32f, 96f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                verticalLineTo(56f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                horizontalLineTo(32f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(88f)
                arcTo(8f, 8f, 0f, false, false, 32f, 96f)
                close()
            }
        }.build()
        return _CubeFocus!!
    }

@Suppress("ObjectPropertyName")
private var _CubeFocus: ImageVector? = null
