package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Rug: ImageVector
    get() {
        if (_Rug != null) {
            return _Rug!!
        }
        _Rug = ImageVector.Builder(
            name = "Rug",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(56f, 48f)
                verticalLineTo(208f)
                horizontalLineTo(200f)
                verticalLineTo(48f)
                close()
                moveToRelative(72f, 120f)
                lineToRelative(-24f, -40f)
                lineToRelative(24f, -40f)
                lineToRelative(24f, 40f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, 8f)
                verticalLineTo(40f)
                horizontalLineTo(160f)
                verticalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(40f)
                horizontalLineTo(112f)
                verticalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(40f)
                horizontalLineTo(64f)
                verticalLineTo(24f)
                arcToRelative(8f, 8f, 0f, false, false, -16f, 0f)
                verticalLineTo(232f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(216f)
                horizontalLineTo(96f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(216f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(216f)
                horizontalLineToRelative(32f)
                verticalLineToRelative(16f)
                arcToRelative(8f, 8f, 0f, false, false, 16f, 0f)
                verticalLineTo(24f)
                arcTo(8f, 8f, 0f, false, false, 200f, 16f)
                close()
                moveToRelative(-8f, 184f)
                horizontalLineTo(64f)
                verticalLineTo(56f)
                horizontalLineTo(192f)
                close()
                moveToRelative(-70.86f, -27.88f)
                arcToRelative(8f, 8f, 0f, false, false, 13.72f, 0f)
                lineToRelative(24f, -40f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -8.24f)
                lineToRelative(-24f, -40f)
                arcToRelative(8f, 8f, 0f, false, false, -13.72f, 0f)
                lineToRelative(-24f, 40f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 8.24f)
                close()
                moveTo(128f, 103.55f)
                lineTo(142.67f, 128f)
                lineTo(128f, 152.45f)
                lineTo(113.33f, 128f)
                close()
            }
        }.build()
        return _Rug!!
    }

@Suppress("ObjectPropertyName")
private var _Rug: ImageVector? = null
