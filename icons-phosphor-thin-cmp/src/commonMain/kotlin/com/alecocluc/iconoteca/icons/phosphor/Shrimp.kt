package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Shrimp: ImageVector
    get() {
        if (_Shrimp != null) {
            return _Shrimp!!
        }
        _Shrimp = ImageVector.Builder(
            name = "Shrimp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(140f, 116f)
                arcToRelative(8f, 8f, 0f, true, true, 8f, 8f)
                arcTo(8f, 8f, 0f, false, true, 140f, 116f)
                close()
                moveToRelative(79.93f, -33.35f)
                arcTo(76.07f, 76.07f, 0f, false, true, 144f, 156f)
                horizontalLineTo(112f)
                arcToRelative(16f, 16f, 0f, false, false, 0f, 32f)
                horizontalLineToRelative(56f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(116f)
                verticalLineToRelative(24f)
                horizontalLineToRelative(36f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(96f)
                arcTo(76f, 76f, 0f, false, true, 96f, 76f)
                horizontalLineTo(212f)
                arcToRelative(16f, 16f, 0f, false, false, 0f, -32f)
                horizontalLineTo(128f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, -20f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(84f)
                arcToRelative(24f, 24f, 0f, false, true, 7.93f, 46.65f)
                close()
                moveTo(50.47f, 202.46f)
                lineToRelative(37.78f, -27f)
                arcTo(24.75f, 24.75f, 0f, false, true, 88f, 172f)
                arcToRelative(23.85f, 23.85f, 0f, false, true, 2f, -9.6f)
                lineToRelative(-59.9f, -27.23f)
                arcToRelative(68f, 68f, 0f, false, false, 20.36f, 67.29f)
                close()
                moveToRelative(40.43f, -19f)
                lineTo(57f, 207.64f)
                arcTo(67.59f, 67.59f, 0f, false, false, 96f, 220f)
                horizontalLineToRelative(12f)
                verticalLineTo(195.66f)
                arcTo(24.07f, 24.07f, 0f, false, true, 90.9f, 183.42f)
                close()
                moveTo(108f, 148.34f)
                verticalLineTo(84f)
                horizontalLineTo(96f)
                arcToRelative(68.1f, 68.1f, 0f, false, false, -63.42f, 43.51f)
                lineToRelative(61.89f, 28.13f)
                arcTo(23.94f, 23.94f, 0f, false, true, 108f, 148.34f)
                close()
                moveTo(211.88f, 84f)
                horizontalLineTo(116f)
                verticalLineToRelative(64f)
                horizontalLineToRelative(28f)
                arcTo(68.08f, 68.08f, 0f, false, false, 211.88f, 84f)
                close()
            }
        }.build()
        return _Shrimp!!
    }

@Suppress("ObjectPropertyName")
private var _Shrimp: ImageVector? = null
