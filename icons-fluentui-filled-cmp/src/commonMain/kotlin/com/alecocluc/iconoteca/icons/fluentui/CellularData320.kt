package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CellularData320: ImageVector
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
                moveTo(4.75f, 12f)
                curveToRelative(0.38f, 0f, 0.69f, 0.28f, 0.74f, 0.64f)
                lineToRelative(0.01f, 0.11f)
                verticalLineToRelative(2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.1f)
                verticalLineToRelative(-2.6f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(3f, -2f)
                curveToRelative(0.38f, 0f, 0.69f, 0.28f, 0.74f, 0.64f)
                lineToRelative(0.01f, 0.11f)
                verticalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.1f)
                verticalLineToRelative(-4.6f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
                moveToRelative(3f, -2f)
                curveToRelative(0.38f, 0f, 0.69f, 0.28f, 0.74f, 0.64f)
                lineToRelative(0.01f, 0.11f)
                verticalLineToRelative(6.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0.11f)
                verticalLineTo(8.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                close()
            }
        }.build()
        return _CellularData320!!
    }

@Suppress("ObjectPropertyName")
private var _CellularData320: ImageVector? = null
