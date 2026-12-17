package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CellularData120: ImageVector
    get() {
        if (_CellularData120 != null) {
            return _CellularData120!!
        }
        _CellularData120 = ImageVector.Builder(
            name = "CellularData120",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.5f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0.41f)
                verticalLineTo(15.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.99f, 0.09f)
                verticalLineTo(4.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(-9f, 6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0.4f)
                verticalLineToRelative(5.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.99f, 0.09f)
                verticalLineToRelative(-5.1f)
                curveToRelative(0f, -0.27f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(-3f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0.4f)
                verticalLineToRelative(3.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0.09f)
                verticalLineToRelative(-3.1f)
                curveToRelative(0f, -0.27f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(6f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0.4f)
                verticalLineToRelative(7.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0.09f)
                verticalLineToRelative(-7.1f)
                curveToRelative(0f, -0.27f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(3f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0.41f)
                verticalLineToRelative(9.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0.09f)
                verticalLineTo(6.5f)
                curveToRelative(0f, -0.27f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _CellularData120!!
    }

@Suppress("ObjectPropertyName")
private var _CellularData120: ImageVector? = null
