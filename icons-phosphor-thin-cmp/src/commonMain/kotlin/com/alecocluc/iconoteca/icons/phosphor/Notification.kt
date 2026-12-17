package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Notification: ImageVector
    get() {
        if (_Notification != null) {
            return _Notification!!
        }
        _Notification = ImageVector.Builder(
            name = "Notification",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(212f, 128f)
                verticalLineToRelative(80f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(56f)
                arcTo(12f, 12f, 0f, false, true, 48f, 44f)
                horizontalLineToRelative(80f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(200f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                verticalLineTo(128f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(16f, -68f)
                arcToRelative(32f, 32f, 0f, true, true, -32f, -32f)
                arcTo(32f, 32f, 0f, false, true, 228f, 60f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(24f, 24f, 0f, true, false, -24f, 24f)
                arcTo(24f, 24f, 0f, false, false, 220f, 60f)
                close()
            }
        }.build()
        return _Notification!!
    }

@Suppress("ObjectPropertyName")
private var _Notification: ImageVector? = null
