package com.alecocluc.iconoteca.icons.codicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Codicons.OpenInWindow: ImageVector
    get() {
        if (_OpenInWindow != null) {
            return _OpenInWindow!!
        }
        _OpenInWindow = ImageVector.Builder(
            name = "OpenInWindow",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.499f, 4f)
                curveTo(11.775f, 4.00001f, 11.999f, 4.22401f, 11.999f, 4.5f)
                lineTo(12f, 8.5f)
                curveTo(12f, 8.776f, 11.776f, 9f, 11.5f, 9f)
                curveTo(11.224f, 9f, 11f, 8.776f, 11f, 8.5f)
                verticalLineTo(5.70703f)
                lineTo(3.85449f, 12.8525f)
                curveTo(3.75649f, 12.9505f, 3.628f, 12.999f, 3.5f, 12.999f)
                curveTo(3.37201f, 12.999f, 3.24448f, 12.9495f, 3.14648f, 12.8525f)
                curveTo(2.95148f, 12.6575f, 2.95148f, 12.3415f, 3.14648f, 12.1465f)
                lineTo(10.292f, 5f)
                horizontalLineTo(7.49902f)
                curveTo(7.22302f, 5f, 6.99902f, 4.776f, 6.99902f, 4.5f)
                curveTo(6.99902f, 4.224f, 7.22302f, 4f, 7.49902f, 4f)
                horizontalLineTo(11.499f)
                close()
            }
            path(
                pathFillType = PathFillType.EvenOdd,
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.5f, 1f)
                curveTo(13.879f, 1f, 15f, 2.121f, 15f, 3.5f)
                verticalLineTo(10.5f)
                curveTo(15f, 11.879f, 13.879f, 13f, 12.5f, 13f)
                horizontalLineTo(12f)
                verticalLineTo(13.5f)
                curveTo(12f, 14.879f, 10.879f, 16f, 9.5f, 16f)
                horizontalLineTo(2.5f)
                curveTo(1.121f, 16f, 0f, 14.879f, 0f, 13.5f)
                verticalLineTo(6.5f)
                curveTo(0f, 5.121f, 1.121f, 4f, 2.5f, 4f)
                horizontalLineTo(3f)
                verticalLineTo(3.5f)
                curveTo(3f, 2.121f, 4.121f, 1f, 5.5f, 1f)
                horizontalLineTo(12.5f)
                close()
                moveTo(5.5f, 2f)
                curveTo(4.673f, 2f, 4f, 2.673f, 4f, 3.5f)
                verticalLineTo(9.5f)
                curveTo(4f, 9.776f, 3.776f, 10f, 3.5f, 10f)
                curveTo(3.224f, 10f, 3f, 9.776f, 3f, 9.5f)
                verticalLineTo(5f)
                horizontalLineTo(2.5f)
                curveTo(1.673f, 5f, 1f, 5.673f, 1f, 6.5f)
                verticalLineTo(13.5f)
                curveTo(1f, 14.327f, 1.673f, 15f, 2.5f, 15f)
                horizontalLineTo(9.5f)
                curveTo(10.327f, 15f, 11f, 14.327f, 11f, 13.5f)
                verticalLineTo(13f)
                horizontalLineTo(6.5f)
                curveTo(6.224f, 13f, 6f, 12.776f, 6f, 12.5f)
                curveTo(6f, 12.224f, 6.224f, 12f, 6.5f, 12f)
                horizontalLineTo(12.5f)
                curveTo(13.327f, 12f, 14f, 11.327f, 14f, 10.5f)
                verticalLineTo(3.5f)
                curveTo(14f, 2.673f, 13.327f, 2f, 12.5f, 2f)
                horizontalLineTo(5.5f)
                close()
            }
        }.build()
        return _OpenInWindow!!
    }

@Suppress("ObjectPropertyName")
private var _OpenInWindow: ImageVector? = null
