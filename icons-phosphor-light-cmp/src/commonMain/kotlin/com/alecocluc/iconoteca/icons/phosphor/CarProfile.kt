package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.CarProfile: ImageVector
    get() {
        if (_CarProfile != null) {
            return _CarProfile!!
        }
        _CarProfile = ImageVector.Builder(
            name = "CarProfile",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(240f, 114f)
                horizontalLineTo(210.49f)
                lineToRelative(-43.9f, -43.9f)
                arcToRelative(13.94f, 13.94f, 0f, false, false, -9.9f, -4.1f)
                horizontalLineTo(44.28f)
                arcToRelative(14f, 14f, 0f, false, false, -11.65f, 6.23f)
                lineTo(3f, 116.67f)
                arcTo(6f, 6f, 0f, false, false, 2f, 120f)
                verticalLineToRelative(48f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineTo(34.6f)
                arcToRelative(30f, 30f, 0f, false, false, 58.8f, 0f)
                horizontalLineToRelative(69.2f)
                arcToRelative(30f, 30f, 0f, false, false, 58.8f, 0f)
                horizontalLineTo(240f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(128f)
                arcTo(14f, 14f, 0f, false, false, 240f, 114f)
                close()
                moveTo(42.62f, 78.89f)
                arcTo(2f, 2f, 0f, false, true, 44.28f, 78f)
                horizontalLineTo(156.69f)
                arcToRelative(2f, 2f, 0f, false, true, 1.41f, 0.59f)
                lineTo(193.52f, 114f)
                horizontalLineTo(19.21f)
                close()
                moveTo(64f, 194f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, -18f)
                arcTo(18f, 18f, 0f, false, true, 64f, 194f)
                close()
                moveToRelative(128f, 0f)
                arcToRelative(18f, 18f, 0f, true, true, 18f, -18f)
                arcTo(18f, 18f, 0f, false, true, 192f, 194f)
                close()
                moveToRelative(50f, -26f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(221.4f)
                arcToRelative(30f, 30f, 0f, false, false, -58.8f, 0f)
                horizontalLineTo(93.4f)
                arcToRelative(30f, 30f, 0f, false, false, -58.8f, 0f)
                horizontalLineTo(16f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(126f)
                horizontalLineTo(240f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                close()
            }
        }.build()
        return _CarProfile!!
    }

@Suppress("ObjectPropertyName")
private var _CarProfile: ImageVector? = null
