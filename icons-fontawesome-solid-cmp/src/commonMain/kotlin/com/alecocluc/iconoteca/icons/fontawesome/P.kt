package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.P: ImageVector
    get() {
        if (_P != null) {
            return _P!!
        }
        _P = ImageVector.Builder(
            name = "P",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 64f)
                curveTo(0f, 46.3f, 14.3f, 32f, 32f, 32f)
                lineToRelative(128f, 0f)
                curveToRelative(88.4f, 0f, 160f, 71.6f, 160f, 160f)
                reflectiveCurveTo(248.4f, 352f, 160f, 352f)
                lineToRelative(-96f, 0f)
                lineToRelative(0f, 96f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveTo(0f, 465.7f, 0f, 448f)
                lineTo(0f, 64f)
                close()
                moveTo(64f, 288f)
                lineToRelative(96f, 0f)
                curveToRelative(53f, 0f, 96f, -43f, 96f, -96f)
                reflectiveCurveToRelative(-43f, -96f, -96f, -96f)
                lineToRelative(-96f, 0f)
                lineToRelative(0f, 192f)
                close()
            }
        }.build()
        return _P!!
    }

@Suppress("ObjectPropertyName")
private var _P: ImageVector? = null
