package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Vials: ImageVector
    get() {
        if (_Vials != null) {
            return _Vials!!
        }
        _Vials = ImageVector.Builder(
            name = "Vials",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 0f)
                curveTo(14.3f, 0f, 0f, 14.3f, 0f, 32f)
                reflectiveCurveTo(14.3f, 64f, 32f, 64f)
                lineToRelative(0f, 352f)
                curveToRelative(0f, 53f, 43f, 96f, 96f, 96f)
                reflectiveCurveToRelative(96f, -43f, 96f, -96f)
                lineToRelative(0f, -352f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, 352f)
                curveToRelative(0f, 53f, 43f, 96f, 96f, 96f)
                reflectiveCurveToRelative(96f, -43f, 96f, -96f)
                lineToRelative(0f, -352f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveTo(497.7f, 0f, 480f, 0f)
                lineTo(32f, 0f)
                close()
                moveTo(160f, 64f)
                lineToRelative(0f, 128f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -128f)
                lineToRelative(64f, 0f)
                close()
                moveToRelative(256f, 0f)
                lineToRelative(0f, 128f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, -128f)
                lineToRelative(64f, 0f)
                close()
            }
        }.build()
        return _Vials!!
    }

@Suppress("ObjectPropertyName")
private var _Vials: ImageVector? = null
