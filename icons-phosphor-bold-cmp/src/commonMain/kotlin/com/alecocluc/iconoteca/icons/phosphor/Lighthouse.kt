package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Lighthouse: ImageVector
    get() {
        if (_Lighthouse != null) {
            return _Lighthouse!!
        }
        _Lighthouse = ImageVector.Builder(
            name = "Lighthouse",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220f, 84f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, 12f)
                verticalLineToRelative(8f)
                horizontalLineTo(192.87f)
                lineToRelative(-4.93f, -49.2f)
                arcTo(12f, 12f, 0f, false, false, 184f, 47f)
                lineTo(141.1f, 8.89f)
                lineToRelative(-0.3f, -0.25f)
                arcToRelative(20f, 20f, 0f, false, false, -25.6f, 0f)
                lineToRelative(-0.3f, 0.25f)
                lineTo(72f, 47f)
                arcToRelative(12f, 12f, 0f, false, false, -4f, 7.76f)
                lineTo(63.13f, 104f)
                horizontalLineTo(48f)
                verticalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(20f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineTo(60.72f)
                lineToRelative(-8.63f, 86.1f)
                arcTo(20f, 20f, 0f, false, false, 72f, 236f)
                horizontalLineTo(184f)
                arcToRelative(20f, 20f, 0f, false, false, 19.9f, -21.95f)
                lineTo(195.28f, 128f)
                horizontalLineTo(220f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(96f)
                arcTo(12f, 12f, 0f, false, false, 220f, 84f)
                close()
                moveTo(128f, 29.36f)
                lineTo(144.46f, 44f)
                horizontalLineTo(111.54f)
                close()
                moveTo(90.86f, 68f)
                horizontalLineToRelative(74.28f)
                lineToRelative(3.61f, 36f)
                horizontalLineTo(140f)
                verticalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                verticalLineToRelative(8f)
                horizontalLineTo(87.25f)
                close()
                moveTo(76.42f, 212f)
                lineToRelative(3.21f, -32f)
                horizontalLineToRelative(96.74f)
                lineToRelative(3.21f, 32f)
                close()
                moveTo(174f, 156f)
                horizontalLineTo(82f)
                lineToRelative(2.8f, -28f)
                horizontalLineToRelative(86.32f)
                close()
            }
        }.build()
        return _Lighthouse!!
    }

@Suppress("ObjectPropertyName")
private var _Lighthouse: ImageVector? = null
