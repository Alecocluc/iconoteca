package com.alecocluc.iconoteca.icons.simpleicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val SimpleIcons.Ticktick: ImageVector
    get() {
        if (_Ticktick != null) {
            return _Ticktick!!
        }
        _Ticktick = ImageVector.Builder(
            name = "Ticktick",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 0f)
                curveTo(5.383f, 0f, 0f, 5.383f, 0f, 12f)
                reflectiveCurveToRelative(5.383f, 12f, 12f, 12f)
                reflectiveCurveToRelative(12f, -5.383f, 12f, -12f)
                horizontalLineToRelative(-2.7f)
                curveToRelative(0f, 5.128f, -4.172f, 9.3f, -9.3f, 9.3f)
                curveToRelative(-5.128f, 0f, -9.3f, -4.172f, -9.3f, -9.3f)
                curveToRelative(0f, -5.128f, 4.172f, -9.3f, 9.3f, -9.3f)
                verticalLineTo(0f)
                close()
                moveToRelative(7.4f, 2.583f)
                lineToRelative(-7.505f, 9.371f)
                lineTo(8.388f, 9.08f)
                lineToRelative(-2.002f, 2.436f)
                lineToRelative(4.741f, 3.888f)
                arcToRelative(1.573f, 1.573f, 0f, false, false, 2.231f, -0.233f)
                lineToRelative(8.504f, -10.617f)
                lineTo(19.4f, 2.583f)
                close()
            }
        }.build()
        return _Ticktick!!
    }

@Suppress("ObjectPropertyName")
private var _Ticktick: ImageVector? = null
