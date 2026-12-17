package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.KeyboardShiftUppercase24: ImageVector
    get() {
        if (_KeyboardShiftUppercase24 != null) {
            return _KeyboardShiftUppercase24!!
        }
        _KeyboardShiftUppercase24 = ImageVector.Builder(
            name = "KeyboardShiftUppercase24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.32f, 2.6f)
                curveToRelative(-0.7f, -0.8f, -1.95f, -0.8f, -2.64f, 0f)
                lineToRelative(-8.25f, 9.5f)
                arcTo(1.75f, 1.75f, 0f, false, false, 3.75f, 15f)
                horizontalLineTo(7f)
                verticalLineToRelative(2.25f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(6.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(15f)
                horizontalLineToRelative(3.24f)
                curveToRelative(1.5f, 0f, 2.3f, -1.76f, 1.33f, -2.9f)
                lineToRelative(-8.25f, -9.5f)
                close()
                moveTo(7.75f, 20.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(8.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-8.5f)
                close()
            }
        }.build()
        return _KeyboardShiftUppercase24!!
    }

@Suppress("ObjectPropertyName")
private var _KeyboardShiftUppercase24: ImageVector? = null
