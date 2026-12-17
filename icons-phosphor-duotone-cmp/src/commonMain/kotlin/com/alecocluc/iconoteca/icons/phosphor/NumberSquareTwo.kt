package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.NumberSquareTwo: ImageVector
    get() {
        if (_NumberSquareTwo != null) {
            return _NumberSquareTwo!!
        }
        _NumberSquareTwo = ImageVector.Builder(
            name = "NumberSquareTwo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 48f)
                verticalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(208f)
                arcTo(8f, 8f, 0f, false, true, 216f, 48f)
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
                moveToRelative(0f, 176f)
                horizontalLineTo(48f)
                verticalLineTo(48f)
                horizontalLineTo(208f)
                verticalLineTo(208f)
                close()
                moveToRelative(-48f, -32f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(104f)
                arcToRelative(8f, 8f, 0f, false, true, -6.4f, -12.8f)
                lineToRelative(43.17f, -57.56f)
                arcToRelative(16f, 16f, 0f, true, false, -27.86f, -15f)
                arcToRelative(8f, 8f, 0f, false, true, -15.09f, -5.34f)
                arcToRelative(32.43f, 32.43f, 0f, false, true, 4.62f, -8.59f)
                arcToRelative(32f, 32f, 0f, true, true, 51.11f, 38.52f)
                lineTo(120f, 168f)
                horizontalLineToRelative(32f)
                arcTo(8f, 8f, 0f, false, true, 160f, 176f)
                close()
            }
        }.build()
        return _NumberSquareTwo!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSquareTwo: ImageVector? = null
