package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.PenNibStraight: ImageVector
    get() {
        if (_PenNibStraight != null) {
            return _PenNibStraight!!
        }
        _PenNibStraight = ImageVector.Builder(
            name = "PenNibStraight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(215.17f, 127.43f)
                lineTo(184f, 72f)
                horizontalLineTo(72f)
                lineTo(40.83f, 127.43f)
                arcToRelative(8f, 8f, 0f, false, false, 0.73f, 8.29f)
                lineTo(128f, 248f)
                lineToRelative(86.43f, -112.28f)
                arcTo(8f, 8f, 0f, false, false, 215.17f, 127.43f)
                close()
                moveTo(128f, 152f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 128f, 152f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(222.33f, 123.89f)
                curveToRelative(-0.06f, -0.13f, -0.12f, -0.26f, -0.19f, -0.38f)
                lineTo(192f, 69.9f)
                verticalLineTo(32f)
                arcToRelative(16f, 16f, 0f, false, false, -16f, -16f)
                horizontalLineTo(80f)
                arcTo(16f, 16f, 0f, false, false, 64f, 32f)
                verticalLineTo(69.92f)
                lineTo(33.86f, 123.51f)
                curveToRelative(-0.07f, 0.12f, -0.13f, 0.25f, -0.2f, 0.38f)
                arcToRelative(15.94f, 15.94f, 0f, false, false, 1.46f, 16.57f)
                lineToRelative(0.11f, 0.14f)
                lineToRelative(86.44f, 112.28f)
                arcToRelative(8f, 8f, 0f, false, false, 12.67f, 0f)
                lineTo(220.77f, 140.6f)
                lineToRelative(0.11f, -0.14f)
                arcTo(15.92f, 15.92f, 0f, false, false, 222.33f, 123.89f)
                close()
                moveTo(176f, 32f)
                verticalLineTo(64f)
                horizontalLineTo(80f)
                verticalLineTo(32f)
                close()
                moveTo(128f, 144f)
                arcToRelative(12f, 12f, 0f, true, true, 12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 128f, 144f)
                close()
                moveToRelative(8f, 80.5f)
                verticalLineTo(158.83f)
                arcToRelative(28f, 28f, 0f, true, false, -16f, 0f)
                verticalLineToRelative(65.66f)
                lineTo(48f, 131f)
                lineTo(76.69f, 80f)
                horizontalLineTo(179.32f)
                lineTo(208f, 131f)
                close()
            }
        }.build()
        return _PenNibStraight!!
    }

@Suppress("ObjectPropertyName")
private var _PenNibStraight: ImageVector? = null
