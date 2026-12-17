package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextboxAlignTopArrowClockwise20: ImageVector
    get() {
        if (_TextboxAlignTopArrowClockwise20 != null) {
            return _TextboxAlignTopArrowClockwise20!!
        }
        _TextboxAlignTopArrowClockwise20 = ImageVector.Builder(
            name = "TextboxAlignTopArrowClockwise20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.5f, 3f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 5.5f)
                verticalLineToRelative(8.38f)
                lineToRelative(-0.44f, -0.44f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -2.12f, 2.12f)
                lineToRelative(0.44f, 0.44f)
                horizontalLineToRelative(1.41f)
                lineToRelative(-1.14f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(2f, 2f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineTo(16.29f, 17f)
                horizontalLineTo(5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 3f, 14.5f)
                verticalLineToRelative(-9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                horizontalLineToRelative(9f)
                close()
                moveToRelative(-8f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-7f)
                close()
                moveToRelative(0f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-7f)
                close()
            }
        }.build()
        return _TextboxAlignTopArrowClockwise20!!
    }

@Suppress("ObjectPropertyName")
private var _TextboxAlignTopArrowClockwise20: ImageVector? = null
