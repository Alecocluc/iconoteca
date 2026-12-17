package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.PanTool: ImageVector
    get() {
        if (_PanTool != null) {
            return _PanTool!!
        }
        _PanTool = ImageVector.Builder(
            name = "PanTool",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23f, 4f)
                verticalLineToRelative(20f)
                horizontalLineTo(10.02f)
                lineTo(1f, 14.83f)
                lineTo(2.9f, 13f)
                lineTo(8f, 15.91f)
                verticalLineTo(3f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(1f)
                verticalLineTo(0f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(11f)
                horizontalLineToRelative(1f)
                verticalLineTo(1f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(10f)
                horizontalLineToRelative(1f)
                verticalLineTo(4f)
                horizontalLineToRelative(3f)
                close()
            }
        }.build()
        return _PanTool!!
    }

@Suppress("ObjectPropertyName")
private var _PanTool: ImageVector? = null
