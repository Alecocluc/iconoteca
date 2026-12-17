package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClockToolbox32: ImageVector
    get() {
        if (_ClockToolbox32 != null) {
            return _ClockToolbox32!!
        }
        _ClockToolbox32 = ImageVector.Builder(
            name = "ClockToolbox32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 14.5f)
                arcTo(3.5f, 3.5f, 0f, false, false, 3.14f, 17f)
                arcTo(14f, 14f, 0f, true, true, 17.5f, 28.99f)
                lineToRelative(0.01f, -0.23f)
                verticalLineTo(21.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 14f, 18f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -3.5f, -3.5f)
                horizontalLineToRelative(-4f)
                close()
                moveTo(15f, 8f)
                verticalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-4f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                close()
                moveTo(4.5f, 18f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(3.25f)
                curveToRelative(-1.24f, 0f, -2.25f, 1f, -2.25f, 2.25f)
                verticalLineTo(24f)
                horizontalLineToRelative(3.5f)
                verticalLineToRelative(-0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(24f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(24f)
                horizontalLineTo(16f)
                verticalLineToRelative(-2.25f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineTo(12.5f)
                verticalLineTo(18f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                close()
                moveToRelative(2f, -0.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(1.5f)
                horizontalLineTo(6f)
                verticalLineTo(18f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(4.5f, 8f)
                verticalLineToRelative(0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-0.75f)
                horizontalLineTo(16f)
                verticalLineToRelative(3.25f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(3.25f)
                curveTo(2.01f, 31f, 1f, 30f, 1f, 28.75f)
                verticalLineTo(25.5f)
                horizontalLineToRelative(3.5f)
                verticalLineToRelative(0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineToRelative(-0.75f)
                horizontalLineToRelative(5f)
                close()
            }
        }.build()
        return _ClockToolbox32!!
    }

@Suppress("ObjectPropertyName")
private var _ClockToolbox32: ImageVector? = null
