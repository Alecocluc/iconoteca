package com.alecocluc.iconoteca.icons.codicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Codicons.WorktreeSmall: ImageVector
    get() {
        if (_WorktreeSmall != null) {
            return _WorktreeSmall!!
        }
        _WorktreeSmall = ImageVector.Builder(
            name = "WorktreeSmall",
            defaultWidth = 10.dp,
            defaultHeight = 10.dp,
            viewportWidth = 10f,
            viewportHeight = 10f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.854f, 7.14578f)
                curveTo(8.659f, 6.95078f, 8.342f, 6.95078f, 8.147f, 7.14578f)
                curveTo(7.952f, 7.34079f, 7.952f, 7.65778f, 8.147f, 7.85279f)
                lineTo(8.293f, 7.99879f)
                horizontalLineTo(5.75f)
                curveTo(5.337f, 7.99879f, 5f, 7.66279f, 5f, 7.24879f)
                verticalLineTo(3.74879f)
                curveTo(5f, 3.33479f, 5.337f, 2.99879f, 5.75f, 2.99879f)
                horizontalLineTo(8.293f)
                lineTo(8.147f, 3.14479f)
                curveTo(7.952f, 3.33979f, 7.952f, 3.65679f, 8.147f, 3.85179f)
                curveTo(8.245f, 3.94979f, 8.373f, 3.99779f, 8.501f, 3.99779f)
                curveTo(8.629f, 3.99779f, 8.757f, 3.94879f, 8.855f, 3.85179f)
                lineTo(9.855f, 2.85179f)
                curveTo(10.05f, 2.65679f, 10.05f, 2.33979f, 9.855f, 2.14479f)
                lineTo(8.855f, 1.14479f)
                curveTo(8.66f, 0.949785f, 8.343f, 0.949785f, 8.148f, 1.14479f)
                curveTo(7.953f, 1.33979f, 7.953f, 1.65679f, 8.148f, 1.85179f)
                lineTo(8.294f, 1.99779f)
                horizontalLineTo(5.751f)
                curveTo(4.786f, 1.99779f, 4.001f, 2.78279f, 4.001f, 3.74779f)
                verticalLineTo(4.99779f)
                horizontalLineTo(0.5f)
                curveTo(0.224f, 4.99779f, 0f, 5.22179f, 0f, 5.49779f)
                curveTo(0f, 5.77379f, 0.224f, 5.99779f, 0.5f, 5.99779f)
                horizontalLineTo(4f)
                verticalLineTo(7.24779f)
                curveTo(4f, 8.21279f, 4.785f, 8.99779f, 5.75f, 8.99779f)
                horizontalLineTo(8.293f)
                lineTo(8.147f, 9.14379f)
                curveTo(7.952f, 9.33879f, 7.952f, 9.65579f, 8.147f, 9.85079f)
                curveTo(8.245f, 9.94878f, 8.373f, 9.99679f, 8.501f, 9.99679f)
                curveTo(8.629f, 9.99679f, 8.757f, 9.94779f, 8.855f, 9.85079f)
                lineTo(9.855f, 8.85078f)
                curveTo(10.05f, 8.65578f, 10.05f, 8.33879f, 9.855f, 8.14378f)
                lineTo(8.855f, 7.14378f)
                lineTo(8.854f, 7.14578f)
                close()
            }
        }.build()
        return _WorktreeSmall!!
    }

@Suppress("ObjectPropertyName")
private var _WorktreeSmall: ImageVector? = null
