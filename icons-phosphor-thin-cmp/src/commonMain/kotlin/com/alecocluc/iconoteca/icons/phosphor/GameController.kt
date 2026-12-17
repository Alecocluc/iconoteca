package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.GameController: ImageVector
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
                moveTo(176f, 108f)
                horizontalLineTo(152f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(24f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                close()
                moveToRelative(-72f, -8f)
                horizontalLineTo(92f)
                verticalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, -8f, 0f)
                verticalLineToRelative(12f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineTo(84f)
                verticalLineToRelative(12f)
                arcToRelative(4f, 4f, 0f, false, false, 8f, 0f)
                verticalLineTo(108f)
                horizontalLineToRelative(12f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(134.21f, 98.36f)
                arcToRelative(32f, 32f, 0f, false, true, -48.84f, 4.27f)
                lineToRelative(-0.17f, -0.18f)
                lineTo(148.29f, 156f)
                horizontalLineTo(107.72f)
                lineTo(66.81f, 202.44f)
                lineToRelative(-0.18f, 0.19f)
                arcTo(32.08f, 32.08f, 0f, false, true, 44f, 212f)
                arcToRelative(32f, 32f, 0f, false, true, -31.5f, -37.56f)
                lineTo(28.87f, 90.21f)
                arcTo(55.87f, 55.87f, 0f, false, true, 83.89f, 44f)
                horizontalLineTo(172f)
                arcToRelative(56.07f, 56.07f, 0f, false, true, 55.1f, 46.1f)
                arcToRelative(0.29f, 0.29f, 0f, false, true, 0f, 0.1f)
                lineToRelative(16.37f, 84.16f)
                arcTo(31.86f, 31.86f, 0f, false, true, 238.21f, 198.36f)
                close()
                moveTo(172f, 148f)
                arcToRelative(48f, 48f, 0f, true, false, 0f, -96f)
                horizontalLineTo(83.9f)
                arcTo(47.9f, 47.9f, 0f, false, false, 36.74f, 91.67f)
                lineTo(20.36f, 175.9f)
                arcToRelative(24f, 24f, 0f, false, false, 19.48f, 27.73f)
                arcToRelative(24f, 24f, 0f, false, false, 21f, -6.58f)
                lineToRelative(42f, -47.69f)
                arcToRelative(4f, 4f, 0f, false, true, 3f, -1.36f)
                close()
                moveToRelative(63.63f, 27.83f)
                lineToRelative(-11f, -56.66f)
                arcTo(56.09f, 56.09f, 0f, false, true, 172f, 156f)
                horizontalLineTo(159f)
                lineToRelative(36.16f, 41.06f)
                arcToRelative(24f, 24f, 0f, false, false, 40.52f, -21.23f)
                close()
            }
        }.build()
        return _GameController!!
    }

@Suppress("ObjectPropertyName")
private var _GameController: ImageVector? = null
