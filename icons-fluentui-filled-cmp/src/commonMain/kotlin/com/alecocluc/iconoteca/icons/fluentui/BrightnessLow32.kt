package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BrightnessLow32: ImageVector
    get() {
        if (_BrightnessLow32 != null) {
            return _BrightnessLow32!!
        }
        _BrightnessLow32 = ImageVector.Builder(
            name = "BrightnessLow32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(5f)
                close()
                moveToRelative(6f, 11f)
                arcToRelative(7f, 7f, 0f, true, true, -14f, 0f)
                arcToRelative(7f, 7f, 0f, false, true, 14f, 0f)
                close()
                moveToRelative(-2f, 0f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, -5f)
                verticalLineToRelative(10f)
                arcToRelative(5f, 5f, 0f, false, false, 5f, -5f)
                close()
                moveToRelative(7f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                close()
                moveToRelative(-11f, 9f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(-9f, -9f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                close()
                moveToRelative(0.7f, -8.7f)
                arcToRelative(1f, 1f, 0f, false, false, -1.4f, 1.4f)
                lineToRelative(1f, 1f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, -1.4f)
                lineToRelative(-1f, -1f)
                close()
                moveTo(7.3f, 24.7f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                lineToRelative(1f, -1f)
                arcToRelative(1f, 1f, 0f, true, false, -1.4f, -1.4f)
                lineToRelative(-1f, 1f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.4f)
                close()
                moveToRelative(16f, -17.4f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 1.4f)
                lineToRelative(-1f, 1f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.4f)
                lineToRelative(1f, -1f)
                close()
                moveToRelative(0f, 17.4f)
                lineToRelative(-1f, -1f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, -1.4f)
                lineToRelative(1f, 1f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 1.4f)
                close()
            }
        }.build()
        return _BrightnessLow32!!
    }

@Suppress("ObjectPropertyName")
private var _BrightnessLow32: ImageVector? = null
