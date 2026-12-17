package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DataHistogram20: ImageVector
    get() {
        if (_DataHistogram20 != null) {
            return _DataHistogram20!!
        }
        _DataHistogram20 = ImageVector.Builder(
            name = "DataHistogram20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 4.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-1f)
                curveTo(8.67f, 3f, 8f, 3.67f, 8f, 4.5f)
                verticalLineTo(17f)
                horizontalLineToRelative(4f)
                verticalLineTo(4.5f)
                close()
                moveTo(13f, 6f)
                verticalLineToRelative(11f)
                horizontalLineToRelative(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(8f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineToRelative(-2f)
                close()
                moveTo(5f, 9f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(8f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(11f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                close()
            }
        }.build()
        return _DataHistogram20!!
    }

@Suppress("ObjectPropertyName")
private var _DataHistogram20: ImageVector? = null
