package com.alecocluc.iconoteca.icons.codicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Codicons.DiffIgnored: ImageVector
    get() {
        if (_DiffIgnored != null) {
            return _DiffIgnored!!
        }
        _DiffIgnored = ImageVector.Builder(
            name = "DiffIgnored",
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
                moveTo(10.854f, 4.146f)
                curveTo(11.049f, 4.341f, 11.049f, 4.658f, 10.854f, 4.853f)
                lineTo(4.854f, 10.853f)
                curveTo(4.756f, 10.951f, 4.628f, 10.999f, 4.5f, 10.999f)
                curveTo(4.372f, 10.999f, 4.244f, 10.95f, 4.146f, 10.853f)
                curveTo(3.951f, 10.658f, 3.951f, 10.341f, 4.146f, 10.146f)
                lineTo(10.146f, 4.146f)
                curveTo(10.341f, 3.951f, 10.659f, 3.951f, 10.854f, 4.146f)
                close()
            }
        }.build()
        return _DiffIgnored!!
    }

@Suppress("ObjectPropertyName")
private var _DiffIgnored: ImageVector? = null
