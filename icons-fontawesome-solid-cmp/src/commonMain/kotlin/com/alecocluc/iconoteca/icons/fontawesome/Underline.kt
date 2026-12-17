package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Underline: ImageVector
    get() {
        if (_Underline != null) {
            return _Underline!!
        }
        _Underline = ImageVector.Builder(
            name = "Underline",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 32f)
                curveTo(0f, 14.3f, 14.3f, 0f, 32f, 0f)
                lineTo(96f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveTo(113.7f, 64f, 96f, 64f)
                lineToRelative(0f, 160f)
                curveToRelative(0f, 53f, 43f, 96f, 96f, 96f)
                reflectiveCurveToRelative(96f, -43f, 96f, -96f)
                lineToRelative(0f, -160f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveTo(270.3f, 0f, 288f, 0f)
                lineToRelative(64f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(0f, 160f)
                curveToRelative(0f, 88.4f, -71.6f, 160f, -160f, 160f)
                reflectiveCurveTo(32f, 312.4f, 32f, 224f)
                lineTo(32f, 64f)
                curveTo(14.3f, 64f, 0f, 49.7f, 0f, 32f)
                close()
                moveTo(0f, 480f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(320f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineTo(32f, 512f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                close()
            }
        }.build()
        return _Underline!!
    }

@Suppress("ObjectPropertyName")
private var _Underline: ImageVector? = null
