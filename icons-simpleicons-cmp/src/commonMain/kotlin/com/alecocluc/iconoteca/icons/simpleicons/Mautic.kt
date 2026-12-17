package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Mautic: ImageVector
    get() {
        if (_Mautic != null) {
            return _Mautic!!
        }
        _Mautic = ImageVector.Builder(
            name = "Mautic",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.394f, 0f, 0f, 5.374f, 0f, 12f)
                reflectiveCurveToRelative(5.394f, 12f, 12f, 12f)
                curveToRelative(6.626f, 0f, 12f, -5.394f, 12f, -11.98f)
                arcToRelative(11.88f, 11.88f, 0f, false, false, -0.727f, -4.12f)
                arcToRelative(0.815f, 0.815f, 0f, false, false, -1.05f, -0.486f)
                arcToRelative(0.815f, 0.815f, 0f, false, false, -0.486f, 1.05f)
                curveToRelative(0.425f, 1.132f, 0.627f, 2.324f, 0.627f, 3.556f)
                curveToRelative(0f, 5.717f, -4.647f, 10.364f, -10.364f, 10.364f)
                curveToRelative(-5.717f, 0f, -10.363f, -4.647f, -10.363f, -10.364f)
                curveTo(1.637f, 6.303f, 6.283f, 1.657f, 12f, 1.657f)
                curveToRelative(1.374f, 0f, 2.707f, 0.262f, 3.98f, 0.787f)
                arcTo(0.843f, 0.843f, 0f, false, false, 17.05f, 2f)
                arcToRelative(0.843f, 0.843f, 0f, false, false, -0.444f, -1.07f)
                arcTo(11.588f, 11.588f, 0f, false, false, 12f, 0f)
                close()
                moveToRelative(8.08f, 4.323f)
                lineToRelative(-3.595f, 0.707f)
                lineToRelative(0.646f, 0.647f)
                lineTo(12f, 11.111f)
                lineTo(7.616f, 6.606f)
                lineTo(5.091f, 17.051f)
                horizontalLineToRelative(2.343f)
                lineToRelative(1.394f, -5.799f)
                lineTo(12f, 14.707f)
                lineToRelative(6.788f, -7.394f)
                lineToRelative(0.646f, 0.667f)
                close()
                moveToRelative(-2.828f, 6.445f)
                lineToRelative(-1.858f, 1.94f)
                lineToRelative(1.03f, 4.343f)
                horizontalLineToRelative(2.344f)
                close()
            }
        }.build()
        return _Mautic!!
    }

@Suppress("ObjectPropertyName")
private var _Mautic: ImageVector? = null
