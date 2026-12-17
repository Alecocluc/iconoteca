package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Notification: ImageVector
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
                moveTo(214f, 128f)
                verticalLineToRelative(80f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineTo(48f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, -14f)
                verticalLineTo(56f)
                arcTo(14f, 14f, 0f, false, true, 48f, 42f)
                horizontalLineToRelative(80f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineTo(208f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineTo(200f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(128f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveToRelative(16f, -68f)
                arcToRelative(34f, 34f, 0f, true, true, -34f, -34f)
                arcTo(34f, 34f, 0f, false, true, 230f, 60f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(22f, 22f, 0f, true, false, -22f, 22f)
                arcTo(22f, 22f, 0f, false, false, 218f, 60f)
                close()
            }
        }.build()
        return _Notification!!
    }

@Suppress("ObjectPropertyName")
private var _Notification: ImageVector? = null
