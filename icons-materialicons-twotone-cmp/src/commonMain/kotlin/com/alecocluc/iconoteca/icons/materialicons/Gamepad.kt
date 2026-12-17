package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Gamepad: ImageVector
    get() {
        if (_Gamepad != null) {
            return _Gamepad!!
        }
        _Gamepad = ImageVector.Builder(
            name = "Gamepad",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(6.67f, 11f)
                horizontalLineTo(4f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2.67f)
                lineToRelative(1f, -1f)
                close()
                moveTo(13f, 6.67f)
                verticalLineTo(4f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2.67f)
                lineToRelative(1f, 1f)
                close()
                moveToRelative(-2f, 10.66f)
                verticalLineTo(20f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-2.67f)
                lineToRelative(-1f, -1f)
                close()
                moveTo(16.33f, 12f)
                lineToRelative(1f, 1f)
                horizontalLineTo(20f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(-2.67f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 16.5f)
                verticalLineTo(22f)
                horizontalLineToRelative(6f)
                verticalLineToRelative(-5.5f)
                lineToRelative(-3f, -3f)
                lineToRelative(-3f, 3f)
                close()
                moveToRelative(4f, 3.5f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-2.67f)
                lineToRelative(1f, -1f)
                lineToRelative(1f, 1f)
                verticalLineTo(20f)
                close()
                moveToRelative(2f, -12.5f)
                verticalLineTo(2f)
                horizontalLineTo(9f)
                verticalLineToRelative(5.5f)
                lineToRelative(3f, 3f)
                lineToRelative(3f, -3f)
                close()
                moveTo(11f, 4f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(2.67f)
                lineToRelative(-1f, 1f)
                lineToRelative(-1f, -1f)
                verticalLineTo(4f)
                close()
                moveTo(7.5f, 9f)
                horizontalLineTo(2f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(5.5f)
                lineToRelative(3f, -3f)
                lineToRelative(-3f, -3f)
                close()
                moveToRelative(-0.83f, 4f)
                horizontalLineTo(4f)
                verticalLineToRelative(-2f)
                horizontalLineToRelative(2.67f)
                lineToRelative(1f, 1f)
                lineToRelative(-1f, 1f)
                close()
                moveToRelative(9.83f, -4f)
                lineToRelative(-3f, 3f)
                lineToRelative(3f, 3f)
                horizontalLineTo(22f)
                verticalLineTo(9f)
                horizontalLineToRelative(-5.5f)
                close()
                moveToRelative(3.5f, 4f)
                horizontalLineToRelative(-2.67f)
                lineToRelative(-1f, -1f)
                lineToRelative(1f, -1f)
                horizontalLineTo(20f)
                verticalLineToRelative(2f)
                close()
            }
        }.build()
        return _Gamepad!!
    }

@Suppress("ObjectPropertyName")
private var _Gamepad: ImageVector? = null
