package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.GameController: ImageVector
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
                moveTo(247.44f, 173.75f)
                arcToRelative(0.68f, 0.68f, 0f, false, false, 0f, -0.14f)
                lineTo(231.05f, 89.44f)
                curveToRelative(0f, -0.06f, 0f, -0.12f, 0f, -0.18f)
                arcTo(60.08f, 60.08f, 0f, false, false, 172f, 40f)
                horizontalLineTo(83.89f)
                arcToRelative(59.88f, 59.88f, 0f, false, false, -59f, 49.52f)
                lineTo(8.58f, 173.61f)
                arcToRelative(0.68f, 0.68f, 0f, false, false, 0f, 0.14f)
                arcToRelative(36f, 36f, 0f, false, false, 60.9f, 31.71f)
                lineToRelative(0.35f, -0.37f)
                lineTo(109.52f, 160f)
                horizontalLineToRelative(37f)
                lineToRelative(39.71f, 45.09f)
                curveToRelative(0.11f, 0.13f, 0.23f, 0.25f, 0.35f, 0.37f)
                arcTo(36.08f, 36.08f, 0f, false, false, 212f, 216f)
                arcToRelative(36f, 36f, 0f, false, false, 35.43f, -42.25f)
                close()
                moveTo(104f, 112f)
                horizontalLineTo(96f)
                verticalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineToRelative(-8f)
                horizontalLineTo(72f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, -16f)
                horizontalLineToRelative(8f)
                verticalLineTo(88f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                close()
                moveToRelative(40f, -8f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineToRelative(24f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(152f)
                arcTo(8f, 8f, 0f, false, true, 144f, 104f)
                close()
                moveToRelative(84.37f, 87.47f)
                arcToRelative(19.84f, 19.84f, 0f, false, true, -12.9f, 8.23f)
                arcTo(20.09f, 20.09f, 0f, false, true, 198f, 194.31f)
                lineTo(167.8f, 160f)
                horizontalLineTo(172f)
                arcToRelative(60f, 60f, 0f, false, false, 51f, -28.38f)
                lineToRelative(8.74f, 45f)
                arcTo(19.82f, 19.82f, 0f, false, true, 228.37f, 191.47f)
                close()
            }
        }.build()
        return _GameController!!
    }

@Suppress("ObjectPropertyName")
private var _GameController: ImageVector? = null
