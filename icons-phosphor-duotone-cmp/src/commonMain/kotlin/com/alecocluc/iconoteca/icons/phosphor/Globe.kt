package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Globe: ImageVector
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
                fillAlpha = 0.2f,
            ) {
                moveTo(224f, 128f)
                arcToRelative(96f, 96f, 0f, true, true, -96f, -96f)
                arcTo(96f, 96f, 0f, false, true, 224f, 128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(128f, 24f)
                arcTo(104f, 104f, 0f, true, false, 232f, 128f)
                arcTo(104.11f, 104.11f, 0f, false, false, 128f, 24f)
                close()
                moveTo(101.63f, 168f)
                horizontalLineToRelative(52.74f)
                curveTo(149f, 186.34f, 140f, 202.87f, 128f, 215.89f)
                curveTo(116f, 202.87f, 107f, 186.34f, 101.63f, 168f)
                close()
                moveTo(98f, 152f)
                arcToRelative(145.72f, 145.72f, 0f, false, true, 0f, -48f)
                horizontalLineToRelative(60f)
                arcToRelative(145.72f, 145.72f, 0f, false, true, 0f, 48f)
                close()
                moveTo(40f, 128f)
                arcToRelative(87.61f, 87.61f, 0f, false, true, 3.33f, -24f)
                horizontalLineTo(81.79f)
                arcToRelative(161.79f, 161.79f, 0f, false, false, 0f, 48f)
                horizontalLineTo(43.33f)
                arcTo(87.61f, 87.61f, 0f, false, true, 40f, 128f)
                close()
                moveTo(154.37f, 88f)
                horizontalLineTo(101.63f)
                curveTo(107f, 69.66f, 116f, 53.13f, 128f, 40.11f)
                curveTo(140f, 53.13f, 149f, 69.66f, 154.37f, 88f)
                close()
                moveToRelative(19.84f, 16f)
                horizontalLineToRelative(38.46f)
                arcToRelative(88.15f, 88.15f, 0f, false, true, 0f, 48f)
                horizontalLineTo(174.21f)
                arcToRelative(161.79f, 161.79f, 0f, false, false, 0f, -48f)
                close()
                moveToRelative(32.16f, -16f)
                horizontalLineTo(170.94f)
                arcToRelative(142.39f, 142.39f, 0f, false, false, -20.26f, -45f)
                arcTo(88.37f, 88.37f, 0f, false, true, 206.37f, 88f)
                close()
                moveTo(105.32f, 43f)
                arcTo(142.39f, 142.39f, 0f, false, false, 85.06f, 88f)
                horizontalLineTo(49.63f)
                arcTo(88.37f, 88.37f, 0f, false, true, 105.32f, 43f)
                close()
                moveTo(49.63f, 168f)
                horizontalLineTo(85.06f)
                arcToRelative(142.39f, 142.39f, 0f, false, false, 20.26f, 45f)
                arcTo(88.37f, 88.37f, 0f, false, true, 49.63f, 168f)
                close()
                moveToRelative(101.05f, 45f)
                arcToRelative(142.39f, 142.39f, 0f, false, false, 20.26f, -45f)
                horizontalLineToRelative(35.43f)
                arcTo(88.37f, 88.37f, 0f, false, true, 150.68f, 213f)
                close()
            }
        }.build()
        return _Globe!!
    }

@Suppress("ObjectPropertyName")
private var _Globe: ImageVector? = null
