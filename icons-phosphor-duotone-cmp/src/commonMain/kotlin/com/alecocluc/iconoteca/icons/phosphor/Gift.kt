package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Gift: ImageVector
    get() {
        if (_Gift != null) {
            return _Gift!!
        }
        _Gift = ImageVector.Builder(
            name = "Gift",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 128f)
                verticalLineToRelative(72f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(56f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(128f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(216f, 72f)
                horizontalLineTo(180.92f)
                curveToRelative(0.39f, -0.33f, 0.79f, -0.65f, 1.17f, -1f)
                arcTo(29.53f, 29.53f, 0f, false, false, 192f, 49.57f)
                arcTo(32.62f, 32.62f, 0f, false, false, 158.44f, 16f)
                arcTo(29.53f, 29.53f, 0f, false, false, 137f, 25.91f)
                arcToRelative(54.94f, 54.94f, 0f, false, false, -9f, 14.48f)
                arcToRelative(54.94f, 54.94f, 0f, false, false, -9f, -14.48f)
                arcTo(29.53f, 29.53f, 0f, false, false, 97.56f, 16f)
                arcTo(32.62f, 32.62f, 0f, false, false, 64f, 49.57f)
                arcTo(29.53f, 29.53f, 0f, false, false, 73.91f, 71f)
                curveToRelative(0.38f, 0.33f, 0.78f, 0.65f, 1.17f, 1f)
                horizontalLineTo(40f)
                arcTo(16f, 16f, 0f, false, false, 24f, 88f)
                verticalLineToRelative(32f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                verticalLineToRelative(64f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(200f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(136f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(88f)
                arcTo(16f, 16f, 0f, false, false, 216f, 72f)
                close()
                moveTo(149f, 36.51f)
                arcToRelative(13.69f, 13.69f, 0f, false, true, 10f, -4.5f)
                horizontalLineToRelative(0.49f)
                arcTo(16.62f, 16.62f, 0f, false, true, 176f, 49.08f)
                arcToRelative(13.69f, 13.69f, 0f, false, true, -4.5f, 10f)
                curveToRelative(-9.49f, 8.4f, -25.24f, 11.36f, -35f, 12.4f)
                curveTo(137.7f, 60.89f, 141f, 45.5f, 149f, 36.51f)
                close()
                moveToRelative(-64.09f, 0.36f)
                arcTo(16.63f, 16.63f, 0f, false, true, 96.59f, 32f)
                horizontalLineToRelative(0.49f)
                arcToRelative(13.69f, 13.69f, 0f, false, true, 10f, 4.5f)
                curveToRelative(8.39f, 9.48f, 11.35f, 25.2f, 12.39f, 34.92f)
                curveToRelative(-9.72f, -1f, -25.44f, -4f, -34.92f, -12.39f)
                arcToRelative(13.69f, 13.69f, 0f, false, true, -4.5f, -10f)
                arcTo(16.6f, 16.6f, 0f, false, true, 84.87f, 36.87f)
                close()
                moveTo(40f, 88f)
                horizontalLineToRelative(80f)
                verticalLineToRelative(32f)
                horizontalLineTo(40f)
                close()
                moveToRelative(16f, 48f)
                horizontalLineToRelative(64f)
                verticalLineToRelative(64f)
                horizontalLineTo(56f)
                close()
                moveToRelative(144f, 64f)
                horizontalLineTo(136f)
                verticalLineTo(136f)
                horizontalLineToRelative(64f)
                close()
                moveToRelative(16f, -80f)
                horizontalLineTo(136f)
                verticalLineTo(88f)
                horizontalLineToRelative(80f)
                verticalLineToRelative(32f)
                close()
            }
        }.build()
        return _Gift!!
    }

@Suppress("ObjectPropertyName")
private var _Gift: ImageVector? = null
