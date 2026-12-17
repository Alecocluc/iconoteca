package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.CommentDollar: ImageVector
    get() {
        if (_CommentDollar != null) {
            return _CommentDollar!!
        }
        _CommentDollar = ImageVector.Builder(
            name = "CommentDollar",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 480f)
                curveToRelative(141.4f, 0f, 256f, -107.5f, 256f, -240f)
                reflectiveCurveTo(397.4f, 0f, 256f, 0f)
                reflectiveCurveTo(0f, 107.5f, 0f, 240f)
                curveToRelative(0f, 54.3f, 19.2f, 104.3f, 51.6f, 144.5f)
                lineTo(2.8f, 476.8f)
                curveToRelative(-4.8f, 9f, -3.3f, 20f, 3.6f, 27.5f)
                reflectiveCurveToRelative(17.8f, 9.8f, 27.1f, 5.8f)
                lineToRelative(118.4f, -50.7f)
                curveTo(183.7f, 472.6f, 218.9f, 480f, 256f, 480f)
                close()
                moveToRelative(4f, -352f)
                curveToRelative(11f, 0f, 20f, 9f, 20f, 20f)
                lineToRelative(0f, 4f)
                lineToRelative(8f, 0f)
                curveToRelative(11f, 0f, 20f, 9f, 20f, 20f)
                reflectiveCurveToRelative(-9f, 20f, -20f, 20f)
                lineToRelative(-47.5f, 0f)
                curveToRelative(-6.9f, 0f, -12.5f, 5.6f, -12.5f, 12.5f)
                curveToRelative(0f, 6.1f, 4.4f, 11.3f, 10.4f, 12.3f)
                lineToRelative(41.7f, 7f)
                curveToRelative(25.3f, 4.2f, 43.9f, 26.1f, 43.9f, 51.8f)
                curveToRelative(0f, 26.1f, -19f, 47.7f, -44f, 51.8f)
                lineToRelative(0f, 4.7f)
                curveToRelative(0f, 11f, -9f, 20f, -20f, 20f)
                reflectiveCurveToRelative(-20f, -9f, -20f, -20f)
                lineToRelative(0f, -4f)
                lineToRelative(-24f, 0f)
                curveToRelative(-11f, 0f, -20f, -9f, -20f, -20f)
                reflectiveCurveToRelative(9f, -20f, 20f, -20f)
                lineToRelative(55.5f, 0f)
                curveToRelative(6.9f, 0f, 12.5f, -5.6f, 12.5f, -12.5f)
                curveToRelative(0f, -6.1f, -4.4f, -11.3f, -10.4f, -12.3f)
                lineToRelative(-41.7f, -7f)
                curveToRelative(-25.3f, -4.2f, -43.9f, -26.1f, -43.9f, -51.8f)
                curveToRelative(0f, -28.8f, 23.2f, -52.2f, 52f, -52.5f)
                lineToRelative(0f, -4f)
                curveToRelative(0f, -11f, 9f, -20f, 20f, -20f)
                close()
            }
        }.build()
        return _CommentDollar!!
    }

@Suppress("ObjectPropertyName")
private var _CommentDollar: ImageVector? = null
