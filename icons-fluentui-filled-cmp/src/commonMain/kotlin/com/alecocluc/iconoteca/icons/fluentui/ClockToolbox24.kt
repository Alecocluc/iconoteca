package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ClockToolbox24: ImageVector
    get() {
        if (_ClockToolbox24 != null) {
            return _ClockToolbox24!!
        }
        _ClockToolbox24 = ImageVector.Builder(
            name = "ClockToolbox24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.25f, 12.5f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineTo(11f)
                horizontalLineToRelative(3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                close()
                moveTo(13f, 1f)
                arcToRelative(10f, 10f, 0f, false, false, -9.98f, 10.61f)
                arcTo(2.74f, 2.74f, 0f, false, true, 4.75f, 11f)
                horizontalLineToRelative(3.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 11f, 13.75f)
                verticalLineToRelative(0.3f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2f, 2.45f)
                verticalLineTo(21f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, -20f)
                close()
                moveTo(8.25f, 13.5f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, 0.25f)
                verticalLineTo(15f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-1.25f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, -0.25f)
                close()
                moveTo(3f, 15f)
                verticalLineToRelative(-1.25f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineTo(15f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(18f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(0.5f)
                horizontalLineTo(4f)
                verticalLineToRelative(-0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(0.5f)
                horizontalLineTo(1f)
                verticalLineToRelative(-1.5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineTo(3f)
                close()
                moveToRelative(6f, 4.5f)
                verticalLineTo(19f)
                horizontalLineTo(4f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(19f)
                horizontalLineTo(1f)
                verticalLineToRelative(2.5f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(8f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(19f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                close()
            }
        }.build()
        return _ClockToolbox24!!
    }

@Suppress("ObjectPropertyName")
private var _ClockToolbox24: ImageVector? = null
