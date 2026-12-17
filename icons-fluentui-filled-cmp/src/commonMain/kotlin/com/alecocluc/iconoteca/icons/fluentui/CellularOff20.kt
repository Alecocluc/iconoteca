package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CellularOff20: ImageVector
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
                verticalLineToRelative(4.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, -0.11f)
                verticalLineToRelative(-3.04f)
                lineToRelative(1.5f, 1.5f)
                verticalLineTo(15.36f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, -0.11f)
                verticalLineToRelative(-0.04f)
                lineToRelative(2.65f, 2.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-15f, -15f)
                close()
                moveTo(13f, 10.88f)
                verticalLineTo(6.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, -0.11f)
                verticalLineToRelative(5.74f)
                lineToRelative(-1.5f, -1.5f)
                close()
                moveToRelative(4.48f, 4.48f)
                lineTo(16f, 13.88f)
                lineToRelative(0.01f, -9.13f)
                arcToRelative(0.74f, 0.74f, 0f, false, true, 1.48f, -0.12f)
                lineToRelative(0.01f, 0.1f)
                lineToRelative(-0.01f, 10.52f)
                lineToRelative(-0.01f, 0.1f)
                close()
                moveTo(5.49f, 12.64f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.49f, 0.11f)
                verticalLineToRelative(2.61f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, -0.11f)
                verticalLineToRelative(-2.61f)
                close()
                moveToRelative(3f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.49f, 0.11f)
                verticalLineToRelative(4.61f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, -0.11f)
                verticalLineToRelative(-4.61f)
                close()
            }
        }.build()
        return _CellularOff20!!
    }

@Suppress("ObjectPropertyName")
private var _CellularOff20: ImageVector? = null
