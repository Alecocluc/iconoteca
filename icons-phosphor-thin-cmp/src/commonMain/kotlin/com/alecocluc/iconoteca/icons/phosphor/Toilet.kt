package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Toilet: ImageVector
    get() {
        if (_Toilet != null) {
            return _Toilet!!
        }
        _Toilet = ImageVector.Builder(
            name = "Toilet",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(116f, 64f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(16f)
                arcTo(4f, 4f, 0f, false, true, 116f, 64f)
                close()
                moveToRelative(52f, 130.86f)
                lineToRelative(3.92f, 27.44f)
                arcTo(12f, 12f, 0f, false, true, 160f, 236f)
                horizontalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, true, -11.88f, -13.7f)
                lineTo(88f, 194.86f)
                arcTo(92.11f, 92.11f, 0f, false, true, 36f, 112f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(60f)
                verticalLineTo(40f)
                arcTo(12f, 12f, 0f, false, true, 72f, 28f)
                horizontalLineTo(184f)
                arcToRelative(12f, 12f, 0f, false, true, 12f, 12f)
                verticalLineToRelative(68f)
                horizontalLineToRelative(20f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                arcTo(92.11f, 92.11f, 0f, false, true, 168f, 194.86f)
                close()
                moveTo(68f, 108f)
                horizontalLineTo(188f)
                verticalLineTo(40f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(72f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                close()
                moveToRelative(92.34f, 90.13f)
                arcToRelative(92f, 92f, 0f, false, true, -64.68f, 0f)
                lineTo(92f, 223.43f)
                arcToRelative(4f, 4f, 0f, false, false, 0.94f, 3.19f)
                arcTo(3.93f, 3.93f, 0f, false, false, 96f, 228f)
                horizontalLineToRelative(64f)
                arcToRelative(3.93f, 3.93f, 0f, false, false, 3f, -1.38f)
                arcToRelative(4f, 4f, 0f, false, false, 0.94f, -3.19f)
                close()
                moveTo(211.91f, 116f)
                horizontalLineTo(44.09f)
                arcToRelative(84f, 84f, 0f, false, false, 167.82f, 0f)
                close()
            }
        }.build()
        return _Toilet!!
    }

@Suppress("ObjectPropertyName")
private var _Toilet: ImageVector? = null
