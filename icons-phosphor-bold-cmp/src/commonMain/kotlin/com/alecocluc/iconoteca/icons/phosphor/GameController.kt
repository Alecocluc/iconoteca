package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.GameController: ImageVector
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
            ) {
                moveTo(176f, 116f)
                horizontalLineTo(152f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(24f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                close()
                moveTo(104f, 92f)
                horizontalLineToRelative(-4f)
                verticalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(4f)
                horizontalLineTo(72f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, false, 24f, 0f)
                verticalLineToRelative(-4f)
                horizontalLineToRelative(4f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveTo(244.76f, 202.94f)
                arcToRelative(40f, 40f, 0f, false, true, -61f, 5.35f)
                arcToRelative(7f, 7f, 0f, false, true, -0.53f, -0.56f)
                lineTo(144.67f, 164f)
                horizontalLineTo(111.33f)
                lineTo(72.81f, 207.73f)
                curveToRelative(-0.17f, 0.19f, -0.35f, 0.38f, -0.53f, 0.56f)
                arcTo(40f, 40f, 0f, false, true, 4.62f, 173.05f)
                arcToRelative(1.18f, 1.18f, 0f, false, true, 0f, -0.2f)
                lineTo(21f, 88.79f)
                arcTo(63.88f, 63.88f, 0f, false, true, 83.88f, 36f)
                horizontalLineTo(172f)
                arcToRelative(64.08f, 64.08f, 0f, false, true, 62.93f, 52.48f)
                arcToRelative(1.8f, 1.8f, 0f, false, true, 0f, 0.19f)
                lineToRelative(16.36f, 84.17f)
                arcToRelative(1.77f, 1.77f, 0f, false, true, 0f, 0.2f)
                arcTo(39.74f, 39.74f, 0f, false, true, 244.76f, 202.94f)
                close()
                moveTo(172f, 140f)
                arcToRelative(40f, 40f, 0f, false, false, 0f, -80f)
                horizontalLineTo(83.89f)
                arcTo(39.9f, 39.9f, 0f, false, false, 44.62f, 93.06f)
                arcToRelative(1.55f, 1.55f, 0f, false, false, 0f, 0.21f)
                lineToRelative(-16.34f, 84f)
                arcToRelative(16f, 16f, 0f, false, false, 13f, 18.44f)
                arcToRelative(16.07f, 16.07f, 0f, false, false, 13.86f, -4.21f)
                lineTo(96.9f, 144.07f)
                arcToRelative(12f, 12f, 0f, false, true, 9f, -4.07f)
                close()
                moveToRelative(55.76f, 37.31f)
                lineToRelative(-7f, -35.95f)
                arcToRelative(63.84f, 63.84f, 0f, false, true, -44.27f, 22.46f)
                lineToRelative(24.41f, 27.72f)
                arcToRelative(16f, 16f, 0f, false, false, 26.85f, -14.23f)
                close()
            }
        }.build()
        return _GameController!!
    }

@Suppress("ObjectPropertyName")
private var _GameController: ImageVector? = null
