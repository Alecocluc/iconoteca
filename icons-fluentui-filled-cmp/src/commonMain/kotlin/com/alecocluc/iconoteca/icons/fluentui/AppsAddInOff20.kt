package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AppsAddInOff20: ImageVector
    get() {
        if (_AppsAddInOff20 != null) {
            return _AppsAddInOff20!!
        }
        _AppsAddInOff20 = ImageVector.Builder(
            name = "AppsAddInOff20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 3.98f)
                lineTo(2.15f, 2.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(15f, 15f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-1.13f, -1.13f)
                arcTo(2f, 2f, 0f, false, true, 15f, 17f)
                horizontalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, true, 0.28f, -1.02f)
                close()
                moveTo(14.79f, 15.5f)
                lineToRelative(-4.04f, -4.04f)
                verticalLineToRelative(4.04f)
                horizontalLineToRelative(4.04f)
                close()
                moveTo(8.54f, 9.25f)
                lineTo(4.5f, 5.21f)
                verticalLineToRelative(4.04f)
                horizontalLineToRelative(4.04f)
                close()
                moveTo(9.25f, 5f)
                verticalLineToRelative(2.13f)
                lineToRelative(1.5f, 1.5f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(5.12f)
                lineToRelative(1.5f, 1.5f)
                horizontalLineToRelative(2.13f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                close()
                moveToRelative(3.62f, 5.75f)
                lineToRelative(-1.5f, -1.5f)
                horizontalLineTo(15f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(3.63f)
                lineToRelative(-1.5f, -1.5f)
                verticalLineToRelative(-2.13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-2.13f)
                close()
                moveToRelative(2.63f, -8f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0f)
                verticalLineTo(4.5f)
                horizontalLineToRelative(-1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(14f)
                verticalLineToRelative(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(6f)
                horizontalLineToRelative(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(15.5f)
                verticalLineTo(2.75f)
                close()
                moveToRelative(-6.25f, 8f)
                horizontalLineTo(4.5f)
                verticalLineTo(15f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(4.25f)
                verticalLineToRelative(-4.75f)
                close()
            }
        }.build()
        return _AppsAddInOff20!!
    }

@Suppress("ObjectPropertyName")
private var _AppsAddInOff20: ImageVector? = null
