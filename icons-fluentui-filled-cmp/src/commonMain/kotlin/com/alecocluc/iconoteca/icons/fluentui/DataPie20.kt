package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DataPie20: ImageVector
    get() {
        if (_DataPie20 != null) {
            return _DataPie20!!
        }
        _DataPie20 = ImageVector.Builder(
            name = "DataPie20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.01f, 4.07f)
                arcTo(6.99f, 6.99f, 0f, false, false, 9f, 18f)
                arcToRelative(6.97f, 6.97f, 0f, false, false, 6.93f, -6f)
                verticalLineToRelative(-0.01f)
                lineToRelative(0.05f, -0.45f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.54f)
                horizontalLineTo(10.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 9f, 9.5f)
                verticalLineTo(4.52f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.54f, -0.5f)
                lineToRelative(-0.45f, 0.05f)
                close()
                moveTo(18f, 9.14f)
                curveToRelative(-0.01f, 0.5f, -0.44f, 0.86f, -0.94f, 0.86f)
                horizontalLineTo(11f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(2.94f)
                curveToRelative(0f, -0.5f, 0.37f, -0.93f, 0.86f, -0.94f)
                horizontalLineTo(11f)
                arcToRelative(7f, 7f, 0f, false, true, 7f, 7.14f)
                close()
            }
        }.build()
        return _DataPie20!!
    }

@Suppress("ObjectPropertyName")
private var _DataPie20: ImageVector? = null
