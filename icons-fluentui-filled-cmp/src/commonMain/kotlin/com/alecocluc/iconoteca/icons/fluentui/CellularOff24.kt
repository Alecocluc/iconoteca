package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CellularOff24: ImageVector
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
                verticalLineTo(19f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                verticalLineToRelative(-4.94f)
                lineToRelative(2f, 2f)
                verticalLineTo(19f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                verticalLineToRelative(-0.94f)
                lineToRelative(3.72f, 3.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(3.28f, 2.22f)
                close()
                moveTo(19f, 15.82f)
                lineToRelative(2f, 2f)
                verticalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                verticalLineToRelative(9.82f)
                close()
                moveToRelative(-4f, -4f)
                lineToRelative(2f, 2f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                verticalLineToRelative(2.82f)
                close()
                moveTo(8f, 14f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
                moveToRelative(-4f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0.98f)
                verticalLineToRelative(1.04f)
                arcTo(1f, 1f, 0f, false, true, 4f, 20f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -0.98f)
                verticalLineToRelative(-1.04f)
                arcTo(1f, 1f, 0f, false, true, 4f, 17f)
                close()
            }
        }.build()
        return _CellularOff24!!
    }

@Suppress("ObjectPropertyName")
private var _CellularOff24: ImageVector? = null
