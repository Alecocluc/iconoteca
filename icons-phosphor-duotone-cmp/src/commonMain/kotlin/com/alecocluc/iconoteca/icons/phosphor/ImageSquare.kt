package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.ImageSquare: ImageVector
    get() {
        if (_ImageSquare != null) {
            return _ImageSquare!!
        }
        _ImageSquare = ImageVector.Builder(
            name = "ImageSquare",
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
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, 8f)
                horizontalLineToRelative(8.69f)
                lineTo(166.34f, 106.34f)
                arcToRelative(8f, 8f, 0f, false, true, 11.32f, 0f)
                lineTo(216f, 144.69f)
                verticalLineTo(48f)
                arcTo(8f, 8f, 0f, false, false, 208f, 40f)
                close()
                moveTo(96f, 112f)
                arcToRelative(16f, 16f, 0f, true, true, 16f, -16f)
                arcTo(16f, 16f, 0f, false, true, 96f, 112f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 32f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 48f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 208f, 32f)
                close()
                moveTo(48f, 48f)
                horizontalLineTo(208f)
                verticalLineToRelative(77.38f)
                lineToRelative(-24.69f, -24.7f)
                arcToRelative(16f, 16f, 0f, false, false, -22.62f, 0f)
                lineTo(53.37f, 208f)
                horizontalLineTo(48f)
                close()
                moveTo(208f, 208f)
                horizontalLineTo(76f)
                lineToRelative(96f, -96f)
                lineToRelative(36f, 36f)
                verticalLineToRelative(60f)
                close()
                moveTo(96f, 120f)
                arcTo(24f, 24f, 0f, true, false, 72f, 96f)
                arcTo(24f, 24f, 0f, false, false, 96f, 120f)
                close()
                moveToRelative(0f, -32f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, 8f)
                arcTo(8f, 8f, 0f, false, true, 96f, 88f)
                close()
            }
        }.build()
        return _ImageSquare!!
    }

@Suppress("ObjectPropertyName")
private var _ImageSquare: ImageVector? = null
