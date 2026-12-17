package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BrightnessHigh32: ImageVector
    get() {
        if (_BrightnessHigh32 != null) {
            return _BrightnessHigh32!!
        }
        _BrightnessHigh32 = ImageVector.Builder(
            name = "BrightnessHigh32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 3f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineTo(3f)
                close()
                moveToRelative(6f, 13f)
                arcToRelative(7f, 7f, 0f, true, true, -14f, 0f)
                arcToRelative(7f, 7f, 0f, false, true, 14f, 0f)
                close()
                moveToRelative(-2f, 0f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, -5f)
                verticalLineToRelative(10f)
                arcToRelative(5f, 5f, 0f, false, false, 5f, -5f)
                close()
                moveToRelative(9f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-2f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                close()
                moveTo(17f, 27f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-2f)
                close()
                moveTo(6f, 16f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                close()
                moveToRelative(0.7f, -10.7f)
                arcToRelative(1f, 1f, 0f, true, false, -1.4f, 1.4f)
                lineToRelative(2f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, -1.4f)
                lineToRelative(-2f, -2f)
                close()
                moveTo(5.3f, 26.7f)
                arcToRelative(1f, 1f, 0f, false, false, 1.4f, 0f)
                lineToRelative(2f, -2f)
                arcToRelative(1f, 1f, 0f, true, false, -1.4f, -1.4f)
                lineToRelative(-2f, 2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 1.4f)
                close()
                moveToRelative(20f, -21.4f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 1.4f)
                lineToRelative(-2f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, -1.4f)
                lineToRelative(2f, -2f)
                close()
                moveToRelative(0f, 21.4f)
                lineToRelative(-2f, -2f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, -1.4f)
                lineToRelative(2f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 1.4f)
                close()
            }
        }.build()
        return _BrightnessHigh32!!
    }

@Suppress("ObjectPropertyName")
private var _BrightnessHigh32: ImageVector? = null
