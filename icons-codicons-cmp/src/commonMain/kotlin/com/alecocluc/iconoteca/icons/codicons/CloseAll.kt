package com.alecocluc.iconoteca.icons.codicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Codicons.CloseAll: ImageVector
    get() {
        if (_CloseAll != null) {
            return _CloseAll!!
        }
        _CloseAll = ImageVector.Builder(
            name = "CloseAll",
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
                curveTo(11.552f, 12f, 12f, 11.552f, 12f, 11f)
                verticalLineTo(4f)
                curveTo(12f, 3.449f, 11.552f, 3f, 11f, 3f)
                horizontalLineTo(4f)
                curveTo(3.448f, 3f, 3f, 3.449f, 3f, 4f)
                verticalLineTo(11f)
                curveTo(3f, 11.552f, 3.448f, 12f, 4f, 12f)
                close()
                moveTo(9.854f, 5.146f)
                curveTo(9.659f, 4.951f, 9.342f, 4.951f, 9.147f, 5.146f)
                lineTo(7.501f, 6.792f)
                lineTo(5.855f, 5.146f)
                curveTo(5.66f, 4.951f, 5.343f, 4.951f, 5.148f, 5.146f)
                curveTo(4.953f, 5.341f, 4.953f, 5.658f, 5.148f, 5.853f)
                lineTo(6.794f, 7.499f)
                lineTo(5.148f, 9.145f)
                curveTo(4.953f, 9.34f, 4.953f, 9.657f, 5.148f, 9.852f)
                curveTo(5.246f, 9.95f, 5.374f, 9.998f, 5.502f, 9.998f)
                curveTo(5.63f, 9.998f, 5.758f, 9.949f, 5.856f, 9.852f)
                lineTo(7.502f, 8.206f)
                lineTo(9.148f, 9.852f)
                curveTo(9.246f, 9.95f, 9.374f, 9.998f, 9.502f, 9.998f)
                curveTo(9.63f, 9.998f, 9.758f, 9.949f, 9.856f, 9.852f)
                curveTo(10.051f, 9.657f, 10.051f, 9.34f, 9.856f, 9.145f)
                lineTo(8.21f, 7.499f)
                lineTo(9.856f, 5.853f)
                curveTo(10.051f, 5.658f, 10.051f, 5.341f, 9.856f, 5.146f)
                horizontalLineTo(9.854f)
                close()
            }
        }.build()
        return _CloseAll!!
    }

@Suppress("ObjectPropertyName")
private var _CloseAll: ImageVector? = null
