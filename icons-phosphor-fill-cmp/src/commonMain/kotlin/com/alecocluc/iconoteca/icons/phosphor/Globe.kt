package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Globe: ImageVector
    get() {
        if (_Globe != null) {
            return _Globe!!
        }
        _Globe = ImageVector.Builder(
            name = "Globe",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveToRelative(78.37f, 64f)
                horizontalLineTo(170.94f)
                arcToRelative(142.39f, 142.39f, 0f, false, false, -20.26f, -45f)
                arcTo(88.37f, 88.37f, 0f, false, true, 206.37f, 88f)
                close()
                moveTo(128f, 40.11f)
                curveToRelative(12f, 13f, 21f, 29.55f, 26.37f, 47.89f)
                horizontalLineTo(101.63f)
                curveTo(107f, 69.66f, 116f, 53.13f, 128f, 40.11f)
                close()
                moveTo(96f, 128f)
                arcToRelative(145.29f, 145.29f, 0f, false, true, 2f, -24f)
                horizontalLineToRelative(60f)
                arcToRelative(145.72f, 145.72f, 0f, false, true, 0f, 48f)
                horizontalLineTo(98f)
                arcTo(145.29f, 145.29f, 0f, false, true, 96f, 128f)
                close()
                moveToRelative(5.63f, 40f)
                horizontalLineToRelative(52.74f)
                curveTo(149f, 186.34f, 140f, 202.87f, 128f, 215.89f)
                curveTo(116f, 202.87f, 107f, 186.34f, 101.63f, 168f)
                close()
                moveToRelative(49.05f, 45f)
                arcToRelative(142.39f, 142.39f, 0f, false, false, 20.26f, -45f)
                horizontalLineToRelative(35.43f)
                arcTo(88.37f, 88.37f, 0f, false, true, 150.68f, 213f)
                close()
                moveToRelative(23.53f, -61f)
                arcToRelative(161.79f, 161.79f, 0f, false, false, 0f, -48f)
                horizontalLineToRelative(38.46f)
                arcToRelative(88.15f, 88.15f, 0f, false, true, 0f, 48f)
                close()
            }
        }.build()
        return _Globe!!
    }

@Suppress("ObjectPropertyName")
private var _Globe: ImageVector? = null
