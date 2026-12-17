package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CellularOff20: ImageVector
    get() {
        if (_CellularOff20 != null) {
            return _CellularOff20!!
        }
        _CellularOff20 = ImageVector.Builder(
            name = "CellularOff20",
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
                lineTo(10f, 10.71f)
                verticalLineToRelative(4.88f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, -0.09f)
                verticalLineToRelative(-3.8f)
                lineToRelative(2f, 2f)
                verticalLineTo(15.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, -0.09f)
                verticalLineToRelative(-0.8f)
                lineToRelative(3.15f, 3.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveTo(13f, 10.88f)
                verticalLineTo(6.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, -0.09f)
                verticalLineToRelative(5.47f)
                lineToRelative(-1f, -1f)
                close()
                moveToRelative(3f, 3f)
                verticalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, -0.09f)
                verticalLineTo(14.88f)
                lineToRelative(-1f, -1f)
                close()
                moveToRelative(-8f, -3.47f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0.09f)
                verticalLineToRelative(5f)
                lineToRelative(0.01f, 0.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, -0.09f)
                verticalLineToRelative(-5f)
                lineTo(8f, 10.41f)
                close()
                moveToRelative(-3f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0.09f)
                verticalLineToRelative(3.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, -0.09f)
                verticalLineToRelative(-3.09f)
                close()
            }
        }.build()
        return _CellularOff20!!
    }

@Suppress("ObjectPropertyName")
private var _CellularOff20: ImageVector? = null
