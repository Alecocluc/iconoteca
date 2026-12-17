package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Checkmk: ImageVector
    get() {
        if (_Checkmk != null) {
            return _Checkmk!!
        }
        _Checkmk = ImageVector.Builder(
            name = "Checkmk",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.187f, 8.738f)
                verticalLineToRelative(3.985f)
                lineToRelative(4.883f, -3.157f)
                verticalLineToRelative(8.217f)
                lineToRelative(1.925f, 1.111f)
                lineToRelative(1.926f, -1.111f)
                verticalLineTo(9.57f)
                lineToRelative(4.882f, 3.158f)
                verticalLineTo(8.742f)
                lineToRelative(-6.808f, -4.269f)
                lineToRelative(-6.808f, 4.265f)
                close()
                moveTo(12f, 0f)
                lineToRelative(10.375f, 5.999f)
                verticalLineTo(18f)
                lineTo(12f, 24f)
                lineTo(1.625f, 18.006f)
                verticalLineTo(6.003f)
                lineTo(12f, 0f)
                close()
            }
        }.build()
        return _Checkmk!!
    }

@Suppress("ObjectPropertyName")
private var _Checkmk: ImageVector? = null
