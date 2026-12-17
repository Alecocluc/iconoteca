package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.NumberSquareTwo: ImageVector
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
            ) {
                moveTo(208f, 28f)
                horizontalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 28f, 48f)
                verticalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                horizontalLineTo(208f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                verticalLineTo(48f)
                arcTo(20f, 20f, 0f, false, false, 208f, 28f)
                close()
                moveToRelative(-4f, 176f)
                horizontalLineTo(52f)
                verticalLineTo(52f)
                horizontalLineTo(204f)
                close()
                moveToRelative(-66.43f, -92.76f)
                arcToRelative(12f, 12f, 0f, false, false, -2.35f, -16.82f)
                arcToRelative(12f, 12f, 0f, false, false, -16.8f, 2.36f)
                arcToRelative(11.7f, 11.7f, 0f, false, false, -1.74f, 3.22f)
                arcToRelative(12f, 12f, 0f, false, true, -22.63f, -8f)
                arcToRelative(36.45f, 36.45f, 0f, false, true, 5.2f, -9.67f)
                arcToRelative(36f, 36f, 0f, false, true, 57.5f, 43.34f)
                lineTo(128f, 164f)
                horizontalLineToRelative(24f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                horizontalLineTo(104f)
                arcToRelative(12f, 12f, 0f, false, true, -9.6f, -19.2f)
                close()
            }
        }.build()
        return _NumberSquareTwo!!
    }

@Suppress("ObjectPropertyName")
private var _NumberSquareTwo: ImageVector? = null
