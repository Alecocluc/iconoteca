package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AppsAddInOff20: ImageVector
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
                moveTo(2.85f, 2.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.7f)
                lineToRelative(1.13f, 1.13f)
                arcTo(2f, 2f, 0f, false, false, 3f, 5f)
                verticalLineToRelative(10f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(10f)
                arcToRelative(2f, 2f, 0f, false, false, 1.02f, -0.28f)
                lineToRelative(1.13f, 1.13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveToRelative(12.4f, 13.82f)
                arcTo(1f, 1f, 0f, false, true, 15f, 16f)
                horizontalLineToRelative(-4.5f)
                verticalLineToRelative(-4.8f)
                lineToRelative(4.76f, 4.77f)
                close()
                moveTo(8.8f, 9.5f)
                horizontalLineTo(4f)
                verticalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, 0.03f, -0.26f)
                lineTo(8.8f, 9.5f)
                close()
                moveTo(9.5f, 5f)
                verticalLineToRelative(2.38f)
                lineToRelative(1f, 1f)
                verticalLineTo(5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(5.12f)
                lineToRelative(1f, 1f)
                horizontalLineTo(8.5f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                close()
                moveToRelative(3.12f, 5.5f)
                lineToRelative(-1f, -1f)
                horizontalLineTo(15f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(3.38f)
                lineToRelative(-1f, -1f)
                verticalLineTo(11.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-2.38f)
                close()
                moveToRelative(1.88f, -8f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineTo(6f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2f)
                verticalLineTo(3f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveTo(4f, 10.5f)
                horizontalLineToRelative(5.5f)
                verticalLineTo(16f)
                horizontalLineTo(5f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-4.5f)
                close()
            }
        }.build()
        return _AppsAddInOff20!!
    }

@Suppress("ObjectPropertyName")
private var _AppsAddInOff20: ImageVector? = null
