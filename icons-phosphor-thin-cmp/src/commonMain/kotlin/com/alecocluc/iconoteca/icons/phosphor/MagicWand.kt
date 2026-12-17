package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.MagicWand: ImageVector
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
                moveTo(244f, 152f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(220f)
                verticalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(156f)
                horizontalLineTo(192f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(20f)
                verticalLineTo(128f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                verticalLineToRelative(20f)
                horizontalLineToRelative(20f)
                arcTo(4f, 4f, 0f, false, true, 244f, 152f)
                close()
                moveTo(56f, 68f)
                horizontalLineTo(76f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(68f)
                horizontalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                horizontalLineTo(84f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineTo(60f)
                horizontalLineTo(56f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                close()
                moveTo(184f, 196f)
                horizontalLineTo(172f)
                verticalLineTo(184f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(12f)
                horizontalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(12f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(204f)
                horizontalLineToRelative(12f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(216.48f, 77.17f)
                lineTo(77.17f, 216.49f)
                arcToRelative(12f, 12f, 0f, false, true, -17f, 0f)
                lineTo(39.51f, 195.8f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -17f)
                lineTo(178.83f, 39.51f)
                arcToRelative(12f, 12f, 0f, false, true, 17f, 0f)
                lineTo(216.48f, 60.2f)
                arcTo(12f, 12f, 0f, false, true, 216.48f, 77.17f)
                close()
                moveTo(170.34f, 112f)
                lineTo(144f, 85.66f)
                lineTo(45.17f, 184.49f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 5.65f)
                lineToRelative(20.68f, 20.69f)
                arcToRelative(4f, 4f, 0f, false, false, 5.66f, 0f)
                close()
                moveToRelative(40.49f, -46.14f)
                lineTo(190.14f, 45.17f)
                arcToRelative(4f, 4f, 0f, false, false, -5.66f, 0f)
                lineTo(149.65f, 80f)
                lineTo(176f, 106.34f)
                lineToRelative(34.83f, -34.83f)
                arcTo(4f, 4f, 0f, false, false, 210.83f, 65.86f)
                close()
            }
        }.build()
        return _MagicWand!!
    }

@Suppress("ObjectPropertyName")
private var _MagicWand: ImageVector? = null
