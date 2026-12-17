package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Veed: ImageVector
    get() {
        if (_Veed != null) {
            return _Veed!!
        }
        _Veed = ImageVector.Builder(
            name = "Veed",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(23.9847f, 3.44845f)
                lineToRelative(-6.4707f, 15.8711f)
                arcToRelative(2.41415f, 2.41415f, 0f, false, true, -2.23542f, 1.50241f)
                horizontalLineTo(8.73883f)
                arcToRelative(2.4138f, 2.4138f, 0f, false, true, -2.23388f, -1.5005f)
                lineTo(0.01467f, 3.44846f)
                arcToRelative(0.196f, 0.196f, 0f, false, true, 0.18143f, -0.27042f)
                horizontalLineToRelative(6.5505f)
                arcToRelative(0.3923f, 0.3923f, 0f, false, true, 0.36707f, 0.25392f)
                lineToRelative(4.90577f, 13.08297f)
                lineToRelative(4.8655f, -13.08144f)
                curveToRelative(0.05678f, -0.15342f, 0.20368f, -0.25545f, 0.36708f, -0.25545f)
                horizontalLineToRelative(6.55164f)
                curveToRelative(0.13924f, 0f, 0.23398f, 0.14115f, 0.18181f, 0.26965f)
                close()
            }
        }.build()
        return _Veed!!
    }

@Suppress("ObjectPropertyName")
private var _Veed: ImageVector? = null
