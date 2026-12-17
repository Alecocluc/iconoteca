package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.CallBell: ImageVector
    get() {
        if (_CallBell != null) {
            return _CallBell!!
        }
        _CallBell = ImageVector.Builder(
            name = "CallBell",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 180f)
                horizontalLineTo(232f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineToRelative(-4.09f)
                arcTo(100.16f, 100.16f, 0f, false, false, 140f, 60.72f)
                verticalLineTo(44f)
                horizontalLineToRelative(12f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                horizontalLineTo(104f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                horizontalLineToRelative(12f)
                verticalLineTo(60.72f)
                arcTo(100.16f, 100.16f, 0f, false, false, 28.09f, 156f)
                horizontalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                close()
                moveTo(128f, 84f)
                arcToRelative(76.09f, 76.09f, 0f, false, true, 75.89f, 72f)
                horizontalLineTo(52.11f)
                arcTo(76.09f, 76.09f, 0f, false, true, 128f, 84f)
                close()
                moveTo(244f, 208f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(24f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                horizontalLineTo(232f)
                arcTo(12f, 12f, 0f, false, true, 244f, 208f)
                close()
            }
        }.build()
        return _CallBell!!
    }

@Suppress("ObjectPropertyName")
private var _CallBell: ImageVector? = null
