package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.HandGrabbing: ImageVector
    get() {
        if (_HandGrabbing != null) {
            return _HandGrabbing!!
        }
        _HandGrabbing = ImageVector.Builder(
            name = "HandGrabbing",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(188f, 82f)
                arcToRelative(25.85f, 25.85f, 0f, false, false, -14.59f, 4.49f)
                arcTo(26f, 26f, 0f, false, false, 128f, 75.41f)
                arcTo(26f, 26f, 0f, false, false, 82f, 92f)
                verticalLineToRelative(22f)
                horizontalLineTo(68f)
                arcToRelative(26f, 26f, 0f, false, false, -26f, 26f)
                verticalLineToRelative(12f)
                arcToRelative(86f, 86f, 0f, false, false, 172f, 0f)
                verticalLineTo(108f)
                arcTo(26f, 26f, 0f, false, false, 188f, 82f)
                close()
                moveToRelative(14f, 70f)
                arcToRelative(74f, 74f, 0f, false, true, -148f, 0f)
                verticalLineTo(140f)
                arcToRelative(14f, 14f, 0f, false, true, 14f, -14f)
                horizontalLineTo(82f)
                verticalLineToRelative(26f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(92f)
                arcToRelative(14f, 14f, 0f, false, true, 28f, 0f)
                verticalLineToRelative(28f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(92f)
                arcToRelative(14f, 14f, 0f, false, true, 28f, 0f)
                verticalLineToRelative(28f)
                arcToRelative(6f, 6f, 0f, false, false, 12f, 0f)
                verticalLineTo(108f)
                arcToRelative(14f, 14f, 0f, false, true, 28f, 0f)
                close()
            }
        }.build()
        return _HandGrabbing!!
    }

@Suppress("ObjectPropertyName")
private var _HandGrabbing: ImageVector? = null
