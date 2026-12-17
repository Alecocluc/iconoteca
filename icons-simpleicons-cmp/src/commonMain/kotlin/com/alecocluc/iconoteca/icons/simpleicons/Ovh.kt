package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Ovh: ImageVector
    get() {
        if (_Ovh != null) {
            return _Ovh!!
        }
        _Ovh = ImageVector.Builder(
            name = "Ovh",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.881f, 10.095f)
                lineToRelative(2.563f, -4.45f)
                curveTo(23.434f, 7.389f, 24f, 9.404f, 24f, 11.555f)
                curveToRelative(0f, 2.88f, -1.017f, 5.523f, -2.71f, 7.594f)
                horizontalLineToRelative(-6.62f)
                lineToRelative(2.04f, -3.541f)
                horizontalLineToRelative(-2.696f)
                lineToRelative(3.176f, -5.513f)
                horizontalLineToRelative(2.691f)
                close()
                moveToRelative(-2.32f, -5.243f)
                lineTo(9.333f, 19.14f)
                lineToRelative(0.003f, 0.009f)
                horizontalLineTo(2.709f)
                curveTo(1.014f, 17.077f, 0f, 14.435f, 0f, 11.555f)
                curveToRelative(0f, -2.152f, 0.57f, -4.17f, 1.561f, -5.918f)
                lineTo(5.855f, 13.1f)
                lineTo(10.6f, 4.852f)
                horizontalLineToRelative(6.961f)
                close()
            }
        }.build()
        return _Ovh!!
    }

@Suppress("ObjectPropertyName")
private var _Ovh: ImageVector? = null
