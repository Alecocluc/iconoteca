package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CellularOff24: ImageVector
    get() {
        if (_CellularOff24 != null) {
            return _CellularOff24!!
        }
        _CellularOff24 = ImageVector.Builder(
            name = "CellularOff24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.28f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineTo(11f, 12.06f)
                verticalLineToRelative(7.29f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, -0.1f)
                verticalLineToRelative(-5.69f)
                lineToRelative(2.5f, 2.5f)
                verticalLineToRelative(3.29f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, -0.1f)
                verticalLineToRelative(-1.69f)
                lineToRelative(4.22f, 4.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveTo(19f, 15.82f)
                lineToRelative(1.5f, 1.5f)
                verticalLineTo(5.64f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0.12f)
                verticalLineToRelative(10.06f)
                close()
                moveToRelative(-4f, -4f)
                lineToRelative(1.5f, 1.5f)
                verticalLineTo(8.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.5f, 0.1f)
                verticalLineToRelative(3.07f)
                close()
                moveTo(3.75f, 17f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                lineToRelative(0.01f, 0.1f)
                verticalLineToRelative(1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.1f)
                verticalLineToRelative(-1.6f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(4f, -3f)
                curveToRelative(0.38f, 0f, 0.7f, 0.28f, 0.74f, 0.65f)
                lineToRelative(0.01f, 0.1f)
                verticalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.1f)
                verticalLineToRelative(-4.6f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _CellularOff24!!
    }

@Suppress("ObjectPropertyName")
private var _CellularOff24: ImageVector? = null
