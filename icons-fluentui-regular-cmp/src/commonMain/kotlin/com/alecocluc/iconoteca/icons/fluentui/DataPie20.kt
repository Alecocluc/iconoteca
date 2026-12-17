package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DataPie20: ImageVector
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
                moveTo(18f, 9.14f)
                curveToRelative(-0.01f, 0.5f, -0.44f, 0.86f, -0.94f, 0.86f)
                horizontalLineTo(11f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineTo(2.94f)
                curveToRelative(0f, -0.5f, 0.37f, -0.93f, 0.86f, -0.94f)
                horizontalLineTo(11f)
                arcToRelative(7f, 7f, 0f, false, true, 7f, 7.14f)
                close()
                moveTo(11f, 3f)
                verticalLineToRelative(6f)
                horizontalLineToRelative(6f)
                arcToRelative(6f, 6f, 0f, false, false, -6f, -6f)
                close()
                moveTo(9f, 4.52f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.54f, -0.5f)
                arcToRelative(7f, 7f, 0f, true, false, 7.52f, 7.52f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.54f)
                horizontalLineTo(10.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 9f, 9.5f)
                verticalLineTo(4.52f)
                close()
                moveTo(3f, 11f)
                arcToRelative(6f, 6f, 0f, false, true, 5f, -5.92f)
                verticalLineTo(9.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, 2.5f)
                horizontalLineToRelative(4.42f)
                arcTo(6f, 6f, 0f, false, true, 3f, 11f)
                close()
            }
        }.build()
        return _DataPie20!!
    }

@Suppress("ObjectPropertyName")
private var _DataPie20: ImageVector? = null
