package com.alecocluc.iconoteca.icons.codicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Codicons.GitFetch: ImageVector
    get() {
        if (_GitFetch != null) {
            return _GitFetch!!
        }
        _GitFetch = ImageVector.Builder(
            name = "GitFetch",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.854f, 8.854f)
                lineTo(8.85401f, 13.854f)
                curveTo(8.75601f, 13.952f, 8.62801f, 14f, 8.50001f, 14f)
                curveTo(8.37201f, 14f, 8.24401f, 13.951f, 8.14601f, 13.854f)
                lineTo(3.14601f, 8.854f)
                curveTo(2.95101f, 8.659f, 2.95101f, 8.342f, 3.14601f, 8.147f)
                curveTo(3.34101f, 7.952f, 3.65801f, 7.952f, 3.85301f, 8.147f)
                lineTo(7.99901f, 12.293f)
                verticalLineTo(10.427f)
                curveTo(7.99901f, 10.151f, 8.22301f, 9.927f, 8.49901f, 9.927f)
                curveTo(8.77501f, 9.927f, 8.99901f, 10.151f, 8.99901f, 10.427f)
                verticalLineTo(12.293f)
                lineTo(13.145f, 8.147f)
                curveTo(13.34f, 7.952f, 13.657f, 7.952f, 13.852f, 8.147f)
                curveTo(14.047f, 8.342f, 14.047f, 8.659f, 13.852f, 8.854f)
                horizontalLineTo(13.854f)
                close()
                moveTo(8.50001f, 9f)
                curveTo(8.77601f, 9f, 9.00001f, 8.776f, 9.00001f, 8.5f)
                verticalLineTo(6.5f)
                curveTo(9.00001f, 6.224f, 8.77601f, 6f, 8.50001f, 6f)
                curveTo(8.22401f, 6f, 8.00001f, 6.224f, 8.00001f, 6.5f)
                verticalLineTo(8.5f)
                curveTo(8.00001f, 8.776f, 8.22401f, 9f, 8.50001f, 9f)
                close()
                moveTo(8.50001f, 5f)
                curveTo(8.77601f, 5f, 9.00001f, 4.776f, 9.00001f, 4.5f)
                verticalLineTo(2.5f)
                curveTo(9.00001f, 2.224f, 8.77601f, 2f, 8.50001f, 2f)
                curveTo(8.22401f, 2f, 8.00001f, 2.224f, 8.00001f, 2.5f)
                verticalLineTo(4.5f)
                curveTo(8.00001f, 4.776f, 8.22401f, 5f, 8.50001f, 5f)
                close()
            }
        }.build()
        return _GitFetch!!
    }

@Suppress("ObjectPropertyName")
private var _GitFetch: ImageVector? = null
