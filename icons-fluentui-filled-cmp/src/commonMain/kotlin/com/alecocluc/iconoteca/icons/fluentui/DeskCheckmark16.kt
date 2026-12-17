package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DeskCheckmark16: ImageVector
    get() {
        if (_DeskCheckmark16 != null) {
            return _DeskCheckmark16!!
        }
        _DeskCheckmark16 = ImageVector.Builder(
            name = "DeskCheckmark16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.6f, 7f)
                curveToRelative(0.35f, 0.67f, 0.82f, 1.27f, 1.4f, 1.74f)
                verticalLineToRelative(2.51f)
                curveTo(8f, 12.22f, 7.22f, 13f, 6.25f, 13f)
                horizontalLineToRelative(-3.5f)
                curveTo(1.78f, 13f, 1f, 12.22f, 1f, 11.25f)
                verticalLineTo(7f)
                horizontalLineToRelative(5.6f)
                close()
                moveToRelative(8.4f, 5.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(9.4f)
                curveToRelative(0.36f, -0.18f, 0.7f, -0.4f, 1f, -0.66f)
                verticalLineToRelative(3.76f)
                close()
                moveToRelative(-11.5f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(8f, -8.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, -9f)
                close()
                moveToRelative(2.35f, 2.65f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineTo(10.5f, 5.29f)
                lineToRelative(-0.65f, -0.64f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(1f, 1f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineToRelative(3f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -0.7f)
                close()
                moveTo(6.21f, 3f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, 0f, 3f)
                horizontalLineTo(1f)
                verticalLineTo(4.75f)
                curveTo(1f, 3.78f, 1.78f, 3f, 2.75f, 3f)
                horizontalLineToRelative(3.46f)
                close()
            }
        }.build()
        return _DeskCheckmark16!!
    }

@Suppress("ObjectPropertyName")
private var _DeskCheckmark16: ImageVector? = null
