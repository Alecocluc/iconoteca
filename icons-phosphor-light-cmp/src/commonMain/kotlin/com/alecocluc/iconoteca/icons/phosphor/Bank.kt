package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Bank: ImageVector
    get() {
        if (_Bank != null) {
            return _Bank!!
        }
        _Bank = ImageVector.Builder(
            name = "Bank",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 102f)
                horizontalLineTo(50f)
                verticalLineToRelative(68f)
                horizontalLineTo(32f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineTo(224f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                horizontalLineTo(206f)
                verticalLineTo(102f)
                horizontalLineToRelative(26f)
                arcToRelative(6f, 6f, 0f, false, false, 3.14f, -11.11f)
                lineToRelative(-104f, -64f)
                arcToRelative(6f, 6f, 0f, false, false, -6.28f, 0f)
                lineToRelative(-104f, 64f)
                arcTo(6f, 6f, 0f, false, false, 24f, 102f)
                close()
                moveToRelative(38f, 0f)
                horizontalLineTo(98f)
                verticalLineToRelative(68f)
                horizontalLineTo(62f)
                close()
                moveToRelative(84f, 0f)
                verticalLineToRelative(68f)
                horizontalLineTo(110f)
                verticalLineTo(102f)
                close()
                moveToRelative(48f, 68f)
                horizontalLineTo(158f)
                verticalLineTo(102f)
                horizontalLineToRelative(36f)
                close()
                moveTo(128f, 39f)
                lineToRelative(82.8f, 51f)
                horizontalLineTo(45.2f)
                close()
                moveTo(246f, 208f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(16f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(240f)
                arcTo(6f, 6f, 0f, false, true, 246f, 208f)
                close()
            }
        }.build()
        return _Bank!!
    }

@Suppress("ObjectPropertyName")
private var _Bank: ImageVector? = null
