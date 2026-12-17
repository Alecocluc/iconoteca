package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ImagesSquare: ImageVector
    get() {
        if (_ImagesSquare != null) {
            return _ImagesSquare!!
        }
        _ImagesSquare = ImageVector.Builder(
            name = "ImagesSquare",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(208f, 40f)
                horizontalLineTo(80f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(176f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineTo(96.69f)
                lineToRelative(77.65f, -77.66f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 0f)
                lineTo(216f, 136.69f)
                verticalLineTo(48f)
                arcTo(8f, 8f, 0f, false, false, 208f, 40f)
                close()
                moveToRelative(-88f, 64f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 120f, 104f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 32f)
                horizontalLineTo(80f)
                arcTo(16f, 16f, 0f, false, false, 64f, 48f)
                verticalLineTo(64f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 80f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(176f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(192f)
                horizontalLineToRelative(16f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 208f, 32f)
                close()
                moveTo(80f, 48f)
                horizontalLineTo(208f)
                verticalLineToRelative(69.38f)
                lineToRelative(-16.7f, -16.7f)
                arcToRelative(16f, 16f, 0f, false, false, -22.62f, 0f)
                lineTo(93.37f, 176f)
                horizontalLineTo(80f)
                close()
                moveToRelative(96f, 160f)
                horizontalLineTo(48f)
                verticalLineTo(80f)
                horizontalLineTo(64f)
                verticalLineToRelative(96f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineToRelative(96f)
                close()
                moveToRelative(32f, -32f)
                horizontalLineTo(116f)
                lineToRelative(64f, -64f)
                lineToRelative(28f, 28f)
                verticalLineToRelative(36f)
                close()
                moveToRelative(-88f, -64f)
                arcTo(24f, 24f, 0f, true, false, 96f, 88f)
                arcTo(24f, 24f, 0f, false, false, 120f, 112f)
                close()
                moveToRelative(0f, -32f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, 8f)
                arcTo(8f, 8f, 0f, false, true, 120f, 80f)
                close()
            }
        }.build()
        return _ImagesSquare!!
    }

@Suppress("ObjectPropertyName")
private var _ImagesSquare: ImageVector? = null
