package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Detective: ImageVector
    get() {
        if (_Detective != null) {
            return _Detective!!
        }
        _Detective = ImageVector.Builder(
            name = "Detective",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(104f, 180f)
                arcToRelative(28f, 28f, 0f, true, true, -28f, -28f)
                arcTo(28f, 28f, 0f, false, true, 104f, 180f)
                close()
                moveToRelative(76f, -28f)
                arcToRelative(28f, 28f, 0f, true, false, 28f, 28f)
                arcTo(28f, 28f, 0f, false, false, 180f, 152f)
                close()
                moveTo(166.11f, 51.29f)
                arcToRelative(8f, 8f, 0f, false, false, -12.7f, -0.29f)
                lineTo(140.47f, 66f)
                arcToRelative(16f, 16f, 0f, false, true, -24.94f, 0f)
                lineTo(102.59f, 51f)
                arcToRelative(8f, 8f, 0f, false, false, -12.7f, 0.29f)
                lineTo(40f, 120f)
                horizontalLineTo(216f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(248f, 112f)
                horizontalLineTo(220.08f)
                lineToRelative(-47.5f, -65.41f)
                arcToRelative(16f, 16f, 0f, false, false, -25.31f, -0.72f)
                lineToRelative(-12.85f, 14.9f)
                lineToRelative(-0.2f, 0.23f)
                arcToRelative(7.95f, 7.95f, 0f, false, true, -12.44f, 0f)
                lineToRelative(-0.2f, -0.23f)
                lineToRelative(-12.85f, -14.9f)
                arcToRelative(16f, 16f, 0f, false, false, -25.31f, 0.72f)
                lineTo(35.92f, 112f)
                horizontalLineTo(8f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineTo(248f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveTo(96.34f, 56f)
                lineToRelative(0.19f, 0.24f)
                lineToRelative(12.85f, 14.89f)
                arcToRelative(24f, 24f, 0f, false, false, 37.24f, 0f)
                lineToRelative(12.85f, -14.89f)
                curveToRelative(0.06f, -0.08f, 0.1f, -0.16f, 0.17f, -0.24f)
                lineToRelative(40.66f, 56f)
                horizontalLineTo(55.69f)
                close()
                moveTo(180f, 144f)
                arcToRelative(36f, 36f, 0f, false, false, -35.77f, 32f)
                horizontalLineTo(111.77f)
                arcToRelative(36f, 36f, 0f, true, false, -1.83f, 16f)
                horizontalLineToRelative(36.12f)
                arcTo(36f, 36f, 0f, true, false, 180f, 144f)
                close()
                moveTo(76f, 200f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 76f, 200f)
                close()
                moveToRelative(104f, 0f)
                arcToRelative(20f, 20f, 0f, true, true, 20f, -20f)
                arcTo(20f, 20f, 0f, false, true, 180f, 200f)
                close()
            }
        }.build()
        return _Detective!!
    }

@Suppress("ObjectPropertyName")
private var _Detective: ImageVector? = null
