package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Eject: ImageVector
    get() {
        if (_Eject != null) {
            return _Eject!!
        }
        _Eject = ImageVector.Builder(
            name = "Eject",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 162f)
                horizontalLineTo(48f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, 14f)
                verticalLineToRelative(24f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(176f)
                arcTo(14f, 14f, 0f, false, false, 208f, 162f)
                close()
                moveToRelative(2f, 38f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(176f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                horizontalLineTo(208f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
                moveTo(48.24f, 142f)
                horizontalLineTo(207.76f)
                arcToRelative(14.19f, 14.19f, 0f, false, false, 13.1f, -8.55f)
                arcToRelative(13.61f, 13.61f, 0f, false, false, -2.72f, -14.95f)
                lineTo(144.41f, 41f)
                arcToRelative(22.76f, 22.76f, 0f, false, false, -32.82f, 0f)
                lineTo(37.86f, 118.5f)
                arcToRelative(13.61f, 13.61f, 0f, false, false, -2.72f, 14.95f)
                arcTo(14.19f, 14.19f, 0f, false, false, 48.24f, 142f)
                close()
                moveToRelative(-1.69f, -15.23f)
                lineToRelative(73.73f, -77.51f)
                arcToRelative(10.77f, 10.77f, 0f, false, true, 15.44f, 0f)
                lineToRelative(73.73f, 77.51f)
                arcToRelative(1.67f, 1.67f, 0f, false, true, 0.38f, 2f)
                arcToRelative(2.11f, 2.11f, 0f, false, true, -2.07f, 1.27f)
                horizontalLineTo(48.24f)
                arcToRelative(2.11f, 2.11f, 0f, false, true, -2.07f, -1.27f)
                arcTo(1.67f, 1.67f, 0f, false, true, 46.55f, 126.77f)
                close()
            }
        }.build()
        return _Eject!!
    }

@Suppress("ObjectPropertyName")
private var _Eject: ImageVector? = null
