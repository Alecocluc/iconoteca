package com.alecocluc.iconoteca.icons.codicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Codicons.Report: ImageVector
    get() {
        if (_Report != null) {
            return _Report!!
        }
        _Report = ImageVector.Builder(
            name = "Report",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.5f, 2.00002f)
                horizontalLineTo(3.5f)
                curveTo(2.119f, 2.00002f, 1f, 3.11902f, 1f, 4.50002f)
                verticalLineTo(9.50002f)
                curveTo(1f, 10.881f, 2.119f, 12f, 3.5f, 12f)
                horizontalLineTo(4f)
                verticalLineTo(13.942f)
                curveTo(4f, 14.784f, 4.992f, 15.234f, 5.625f, 14.679f)
                lineTo(8.688f, 11.999f)
                horizontalLineTo(12.5f)
                curveTo(13.881f, 11.999f, 15f, 10.88f, 15f, 9.49902f)
                verticalLineTo(4.49902f)
                curveTo(15f, 3.11802f, 13.881f, 1.99902f, 12.5f, 1.99902f)
                verticalLineTo(2.00002f)
                close()
                moveTo(14f, 9.50002f)
                curveTo(14f, 10.328f, 13.328f, 11f, 12.5f, 11f)
                horizontalLineTo(8.312f)
                lineTo(5f, 13.898f)
                verticalLineTo(11f)
                horizontalLineTo(3.5f)
                curveTo(2.672f, 11f, 2f, 10.328f, 2f, 9.50002f)
                verticalLineTo(4.50002f)
                curveTo(2f, 3.67202f, 2.672f, 3.00002f, 3.5f, 3.00002f)
                horizontalLineTo(12.5f)
                curveTo(13.328f, 3.00002f, 14f, 3.67202f, 14f, 4.50002f)
                verticalLineTo(9.50002f)
                close()
                moveTo(7.508f, 7.09002f)
                lineTo(7.5f, 7.00002f)
                verticalLineTo(4.50002f)
                lineTo(7.508f, 4.41002f)
                curveTo(7.55f, 4.17702f, 7.754f, 4.00002f, 8f, 4.00002f)
                curveTo(8.246f, 4.00002f, 8.45f, 4.17702f, 8.492f, 4.41002f)
                lineTo(8.5f, 4.50002f)
                verticalLineTo(7.00002f)
                lineTo(8.492f, 7.09002f)
                curveTo(8.45f, 7.32302f, 8.246f, 7.50002f, 8f, 7.50002f)
                curveTo(7.754f, 7.50002f, 7.55f, 7.32302f, 7.508f, 7.09002f)
                close()
                moveTo(8.75f, 9.25002f)
                curveTo(8.75f, 9.66402f, 8.414f, 10f, 8f, 10f)
                curveTo(7.586f, 10f, 7.25f, 9.66402f, 7.25f, 9.25002f)
                curveTo(7.25f, 8.83602f, 7.586f, 8.50002f, 8f, 8.50002f)
                curveTo(8.414f, 8.50002f, 8.75f, 8.83602f, 8.75f, 9.25002f)
                close()
            }
        }.build()
        return _Report!!
    }

@Suppress("ObjectPropertyName")
private var _Report: ImageVector? = null
