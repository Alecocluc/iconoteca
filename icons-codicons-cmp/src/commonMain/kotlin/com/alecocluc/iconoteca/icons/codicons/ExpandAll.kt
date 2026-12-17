package com.alecocluc.iconoteca.icons.codicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Codicons.ExpandAll: ImageVector
    get() {
        if (_ExpandAll != null) {
            return _ExpandAll!!
        }
        _ExpandAll = ImageVector.Builder(
            name = "ExpandAll",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 6f)
                verticalLineTo(11f)
                curveTo(15f, 13.21f, 13.21f, 15f, 11f, 15f)
                horizontalLineTo(6f)
                curveTo(5.26f, 15f, 4.62f, 14.6f, 4.27f, 14f)
                horizontalLineTo(11f)
                curveTo(12.65f, 14f, 14f, 12.65f, 14f, 11f)
                verticalLineTo(4.27f)
                curveTo(14.6f, 4.62f, 15f, 5.26f, 15f, 6f)
                close()
                moveTo(11f, 13f)
                horizontalLineTo(4f)
                curveTo(2.897f, 13f, 2f, 12.103f, 2f, 11f)
                verticalLineTo(4f)
                curveTo(2f, 2.897f, 2.897f, 2f, 4f, 2f)
                horizontalLineTo(11f)
                curveTo(12.103f, 2f, 13f, 2.897f, 13f, 4f)
                verticalLineTo(11f)
                curveTo(13f, 12.103f, 12.103f, 13f, 11f, 13f)
                close()
                moveTo(4f, 12f)
                horizontalLineTo(11f)
                curveTo(11.551f, 12f, 12f, 11.552f, 12f, 11f)
                verticalLineTo(4f)
                curveTo(12f, 3.449f, 11.551f, 3f, 11f, 3f)
                horizontalLineTo(4f)
                curveTo(3.449f, 3f, 3f, 3.449f, 3f, 4f)
                verticalLineTo(11f)
                curveTo(3f, 11.552f, 3.449f, 12f, 4f, 12f)
                close()
                moveTo(9.5f, 7f)
                horizontalLineTo(8f)
                verticalLineTo(5.5f)
                curveTo(8f, 5.224f, 7.776f, 5f, 7.5f, 5f)
                curveTo(7.224f, 5f, 7f, 5.224f, 7f, 5.5f)
                verticalLineTo(7f)
                horizontalLineTo(5.5f)
                curveTo(5.224f, 7f, 5f, 7.224f, 5f, 7.5f)
                curveTo(5f, 7.776f, 5.224f, 8f, 5.5f, 8f)
                horizontalLineTo(7f)
                verticalLineTo(9.5f)
                curveTo(7f, 9.776f, 7.224f, 10f, 7.5f, 10f)
                curveTo(7.776f, 10f, 8f, 9.776f, 8f, 9.5f)
                verticalLineTo(8f)
                horizontalLineTo(9.5f)
                curveTo(9.776f, 8f, 10f, 7.776f, 10f, 7.5f)
                curveTo(10f, 7.224f, 9.776f, 7f, 9.5f, 7f)
                close()
            }
        }.build()
        return _ExpandAll!!
    }

@Suppress("ObjectPropertyName")
private var _ExpandAll: ImageVector? = null
