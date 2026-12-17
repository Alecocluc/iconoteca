package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CellularData320: ImageVector
    get() {
        if (_CellularData320 != null) {
            return _CellularData320!!
        }
        _CellularData320 = ImageVector.Builder(
            name = "CellularData320",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 10f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0.41f)
                verticalLineToRelative(5.09f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.99f, 0.09f)
                verticalLineTo(10.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(-3f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0.41f)
                verticalLineToRelative(3.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0.08f)
                verticalLineTo(12.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveToRelative(6f, -4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.5f, 0.4f)
                verticalLineToRelative(7.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0.09f)
                verticalLineTo(8.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
            }
        }.build()
        return _CellularData320!!
    }

@Suppress("ObjectPropertyName")
private var _CellularData320: ImageVector? = null
