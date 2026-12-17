package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Devices: ImageVector
    get() {
        if (_Devices != null) {
            return _Devices!!
        }
        _Devices = ImageVector.Builder(
            name = "Devices",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 72f)
                horizontalLineTo(212f)
                verticalLineTo(64f)
                arcToRelative(28f, 28f, 0f, false, false, -28f, -28f)
                horizontalLineTo(40f)
                arcTo(28f, 28f, 0f, false, false, 12f, 64f)
                verticalLineToRelative(88f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, 28f)
                horizontalLineToRelative(96f)
                verticalLineToRelative(12f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, 28f)
                horizontalLineToRelative(60f)
                arcToRelative(28f, 28f, 0f, false, false, 28f, -28f)
                verticalLineTo(100f)
                arcTo(28f, 28f, 0f, false, false, 224f, 72f)
                close()
                moveTo(40f, 156f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(64f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineTo(184f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineToRelative(8f)
                horizontalLineTo(164f)
                arcToRelative(28f, 28f, 0f, false, false, -28f, 28f)
                verticalLineToRelative(56f)
                close()
                moveToRelative(188f, 36f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(164f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(100f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, -4f)
                horizontalLineToRelative(60f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                close()
                moveTo(124f, 208f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(88f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(24f)
                arcTo(12f, 12f, 0f, false, true, 124f, 208f)
                close()
                moveToRelative(88f, -84f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(188f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineToRelative(12f)
                arcTo(12f, 12f, 0f, false, true, 212f, 124f)
                close()
            }
        }.build()
        return _Devices!!
    }

@Suppress("ObjectPropertyName")
private var _Devices: ImageVector? = null
