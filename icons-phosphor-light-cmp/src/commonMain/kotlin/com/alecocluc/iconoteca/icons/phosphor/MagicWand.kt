package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.MagicWand: ImageVector
    get() {
        if (_MagicWand != null) {
            return _MagicWand!!
        }
        _MagicWand = ImageVector.Builder(
            name = "MagicWand",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(246f, 152f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(222f)
                verticalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(158f)
                horizontalLineTo(192f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(18f)
                verticalLineTo(128f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                verticalLineToRelative(18f)
                horizontalLineToRelative(18f)
                arcTo(6f, 6f, 0f, false, true, 246f, 152f)
                close()
                moveTo(56f, 70f)
                horizontalLineTo(74f)
                verticalLineTo(88f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(70f)
                horizontalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(86f)
                verticalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineTo(58f)
                horizontalLineTo(56f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                close()
                moveTo(184f, 194f)
                horizontalLineTo(174f)
                verticalLineTo(184f)
                arcToRelative(6f, 6f, 0f, false, false, -12f, 0f)
                verticalLineToRelative(10f)
                horizontalLineTo(152f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(10f)
                verticalLineToRelative(10f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(206f)
                horizontalLineToRelative(10f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveTo(217.9f, 78.59f)
                lineTo(78.58f, 217.9f)
                arcToRelative(14f, 14f, 0f, false, true, -19.8f, 0f)
                lineTo(38.09f, 197.21f)
                arcToRelative(14f, 14f, 0f, false, true, 0f, -19.8f)
                lineTo(177.41f, 38.1f)
                arcToRelative(14f, 14f, 0f, false, true, 19.8f, 0f)
                lineTo(217.9f, 58.79f)
                arcTo(14f, 14f, 0f, false, true, 217.9f, 78.59f)
                close()
                moveTo(167.51f, 112f)
                lineTo(144f, 88.49f)
                lineTo(46.58f, 185.9f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 2.83f)
                lineToRelative(20.69f, 20.68f)
                arcToRelative(2f, 2f, 0f, false, false, 2.82f, 0f)
                horizontalLineToRelative(0f)
                close()
                moveToRelative(41.9f, -44.73f)
                lineTo(188.73f, 46.59f)
                arcToRelative(2f, 2f, 0f, false, false, -2.83f, 0f)
                lineTo(152.48f, 80f)
                lineTo(176f, 103.52f)
                lineTo(209.41f, 70.1f)
                arcTo(2f, 2f, 0f, false, false, 209.41f, 67.27f)
                close()
            }
        }.build()
        return _MagicWand!!
    }

@Suppress("ObjectPropertyName")
private var _MagicWand: ImageVector? = null
