package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Konva: ImageVector
    get() {
        if (_Konva != null) {
            return _Konva!!
        }
        _Konva = ImageVector.Builder(
            name = "Konva",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.373f, 0f, 0f, 5.373f, 0f, 12f)
                reflectiveCurveToRelative(5.373f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.373f, 12f, -12f)
                reflectiveCurveTo(18.627f, 0f, 12f, 0f)
                close()
                moveToRelative(1.391f, 18.541f)
                lineToRelative(-0.239f, -3.76f)
                lineToRelative(-2.391f, -1.608f)
                lineToRelative(0.152f, 5.129f)
                lineToRelative(-4.325f, 0.152f)
                lineToRelative(-0.173f, -13.409f)
                lineTo(10.5f, 4.98f)
                lineToRelative(0.087f, 5.346f)
                lineToRelative(2.217f, -1.608f)
                lineToRelative(0.109f, -3.781f)
                lineToRelative(4.412f, 0.283f)
                lineToRelative(-0.348f, 4.586f)
                lineToRelative(-2.608f, 1.608f)
                lineToRelative(2.673f, 1.174f)
                lineToRelative(0.913f, 5.694f)
                lineToRelative(-4.564f, 0.259f)
                close()
            }
        }.build()
        return _Konva!!
    }

@Suppress("ObjectPropertyName")
private var _Konva: ImageVector? = null
