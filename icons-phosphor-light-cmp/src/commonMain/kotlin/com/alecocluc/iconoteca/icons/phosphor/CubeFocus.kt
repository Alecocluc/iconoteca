package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CubeFocus: ImageVector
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
                moveTo(190f, 157.43f)
                verticalLineTo(98.57f)
                arcToRelative(11f, 11f, 0f, false, false, -5.42f, -9.51f)
                lineTo(133.24f, 59.41f)
                arcToRelative(10.49f, 10.49f, 0f, false, false, -10.48f, 0f)
                lineTo(71.43f, 89.06f)
                arcTo(11f, 11f, 0f, false, false, 66f, 98.57f)
                verticalLineToRelative(58.86f)
                arcToRelative(11f, 11f, 0f, false, false, 5.42f, 9.51f)
                lineToRelative(51.34f, 29.65f)
                arcToRelative(10.51f, 10.51f, 0f, false, false, 10.48f, 0f)
                lineToRelative(51.33f, -29.65f)
                arcTo(11f, 11f, 0f, false, false, 190f, 157.43f)
                close()
                moveTo(128f, 70.24f)
                lineTo(172.59f, 96f)
                lineTo(128f, 121.74f)
                lineTo(83.41f, 96f)
                close()
                moveTo(78f, 106.73f)
                lineToRelative(44f, 25.4f)
                verticalLineTo(182.3f)
                lineTo(78f, 156.88f)
                close()
                moveToRelative(56f, 75.57f)
                verticalLineTo(132.13f)
                lineToRelative(44f, -25.4f)
                verticalLineToRelative(50.15f)
                close()
                moveTo(230f, 48f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(54f)
                horizontalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(40f)
                arcTo(6f, 6f, 0f, false, true, 230f, 48f)
                close()
                moveTo(78f, 208f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, -6f)
                verticalLineTo(168f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(34f)
                horizontalLineTo(72f)
                arcTo(6f, 6f, 0f, false, true, 78f, 208f)
                close()
                moveToRelative(152f, -40f)
                verticalLineToRelative(40f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(34f)
                verticalLineTo(168f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveTo(26f, 88f)
                verticalLineTo(48f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineTo(72f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(38f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                close()
            }
        }.build()
        return _CubeFocus!!
    }

@Suppress("ObjectPropertyName")
private var _CubeFocus: ImageVector? = null
