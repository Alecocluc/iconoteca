package com.alecocluc.iconoteca.icons.codicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Codicons.DiffRenamed: ImageVector
    get() {
        if (_DiffRenamed != null) {
            return _DiffRenamed!!
        }
        _DiffRenamed = ImageVector.Builder(
            name = "DiffRenamed",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 1f)
                horizontalLineTo(3.5f)
                curveTo(2.122f, 1f, 1f, 2.122f, 1f, 3.5f)
                verticalLineTo(11.5f)
                curveTo(1f, 12.878f, 2.122f, 14f, 3.5f, 14f)
                horizontalLineTo(11.5f)
                curveTo(12.878f, 14f, 14f, 12.878f, 14f, 11.5f)
                verticalLineTo(3.5f)
                curveTo(14f, 2.122f, 12.878f, 1f, 11.5f, 1f)
                close()
                moveTo(13f, 11.5f)
                curveTo(13f, 12.327f, 12.327f, 13f, 11.5f, 13f)
                horizontalLineTo(3.5f)
                curveTo(2.673f, 13f, 2f, 12.327f, 2f, 11.5f)
                verticalLineTo(3.5f)
                curveTo(2f, 2.673f, 2.673f, 2f, 3.5f, 2f)
                horizontalLineTo(11.5f)
                curveTo(12.327f, 2f, 13f, 2.673f, 13f, 3.5f)
                verticalLineTo(11.5f)
                close()
                moveTo(10.854f, 7.146f)
                curveTo(11.049f, 7.341f, 11.049f, 7.658f, 10.854f, 7.853f)
                lineTo(8.854f, 9.853f)
                curveTo(8.756f, 9.951f, 8.628f, 9.999f, 8.5f, 9.999f)
                curveTo(8.372f, 9.999f, 8.244f, 9.95f, 8.146f, 9.853f)
                curveTo(7.951f, 9.658f, 7.951f, 9.341f, 8.146f, 9.146f)
                lineTo(9.292f, 8f)
                horizontalLineTo(4.499f)
                curveTo(4.223f, 8f, 3.999f, 7.776f, 3.999f, 7.5f)
                curveTo(3.999f, 7.224f, 4.223f, 7f, 4.499f, 7f)
                horizontalLineTo(9.292f)
                lineTo(8.146f, 5.854f)
                curveTo(7.951f, 5.659f, 7.951f, 5.342f, 8.146f, 5.147f)
                curveTo(8.341f, 4.952f, 8.658f, 4.952f, 8.853f, 5.147f)
                lineTo(10.853f, 7.147f)
                lineTo(10.854f, 7.146f)
                close()
            }
        }.build()
        return _DiffRenamed!!
    }

@Suppress("ObjectPropertyName")
private var _DiffRenamed: ImageVector? = null
