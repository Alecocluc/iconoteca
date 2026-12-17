package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.GameController: ImageVector
    get() {
        if (_GameController != null) {
            return _GameController!!
        }
        _GameController = ImageVector.Builder(
            name = "GameController",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216.86f, 207.57f)
                arcToRelative(28f, 28f, 0f, false, true, -24.66f, -7.77f)
                lineTo(150.09f, 152f)
                horizontalLineTo(172f)
                arcToRelative(51.94f, 51.94f, 0f, false, false, 51.2f, -61f)
                horizontalLineToRelative(0f)
                lineToRelative(16.36f, 84.17f)
                arcTo(28f, 28f, 0f, false, true, 216.86f, 207.57f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(176f, 112f)
                horizontalLineTo(152f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
                moveTo(104f, 96f)
                horizontalLineTo(96f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineToRelative(8f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineToRelative(-8f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(241.48f, 200.65f)
                arcToRelative(36f, 36f, 0f, false, true, -54.94f, 4.81f)
                curveToRelative(-0.12f, -0.12f, -0.24f, -0.24f, -0.35f, -0.37f)
                lineTo(146.48f, 160f)
                horizontalLineToRelative(-37f)
                lineTo(69.81f, 205.09f)
                lineToRelative(-0.35f, 0.37f)
                arcTo(36.08f, 36.08f, 0f, false, true, 44f, 216f)
                arcTo(36f, 36f, 0f, false, true, 8.56f, 173.75f)
                arcToRelative(0.68f, 0.68f, 0f, false, true, 0f, -0.14f)
                lineTo(24.93f, 89.52f)
                arcTo(59.88f, 59.88f, 0f, false, true, 83.89f, 40f)
                horizontalLineTo(172f)
                arcToRelative(60.08f, 60.08f, 0f, false, true, 59f, 49.25f)
                curveToRelative(0f, 0.06f, 0f, 0.12f, 0f, 0.18f)
                lineToRelative(16.37f, 84.17f)
                arcToRelative(0.68f, 0.68f, 0f, false, true, 0f, 0.14f)
                arcTo(35.74f, 35.74f, 0f, false, true, 241.48f, 200.65f)
                close()
                moveTo(172f, 144f)
                arcToRelative(44f, 44f, 0f, false, false, 0f, -88f)
                horizontalLineTo(83.89f)
                arcTo(43.9f, 43.9f, 0f, false, false, 40.68f, 92.37f)
                lineToRelative(0f, 0.13f)
                lineTo(24.3f, 176.59f)
                arcTo(20f, 20f, 0f, false, false, 58f, 194.3f)
                lineToRelative(41.92f, -47.59f)
                arcToRelative(8f, 8f, 0f, false, true, 6f, -2.71f)
                close()
                moveToRelative(59.7f, 32.59f)
                lineToRelative(-8.74f, -45f)
                arcTo(60f, 60f, 0f, false, true, 172f, 160f)
                horizontalLineToRelative(-4.2f)
                lineTo(198f, 194.31f)
                arcToRelative(20.09f, 20.09f, 0f, false, false, 17.46f, 5.39f)
                arcToRelative(20f, 20f, 0f, false, false, 16.23f, -23.11f)
                close()
            }
        }.build()
        return _GameController!!
    }

@Suppress("ObjectPropertyName")
private var _GameController: ImageVector? = null
