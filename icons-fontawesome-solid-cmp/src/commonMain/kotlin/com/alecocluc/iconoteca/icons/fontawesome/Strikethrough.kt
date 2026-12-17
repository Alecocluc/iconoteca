package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Strikethrough: ImageVector
    get() {
        if (_Strikethrough != null) {
            return _Strikethrough!!
        }
        _Strikethrough = ImageVector.Builder(
            name = "Strikethrough",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 157.5f)
                curveTo(96f, 88.2f, 152.2f, 32f, 221.5f, 32f)
                lineTo(368f, 32f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineTo(221.5f, 96f)
                curveToRelative(-34f, 0f, -61.5f, 27.5f, -61.5f, 61.5f)
                curveToRelative(0f, 31f, 23.1f, 57.2f, 53.9f, 61f)
                lineToRelative(44.1f, 5.5f)
                lineToRelative(222f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineTo(32f, 288f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(83.1f, 0f)
                curveTo(103f, 204.6f, 96f, 181.8f, 96f, 157.5f)
                close()
                moveTo(349.2f, 336f)
                lineToRelative(65.5f, 0f)
                curveToRelative(0.9f, 6.1f, 1.4f, 12.2f, 1.4f, 18.5f)
                curveToRelative(0f, 69.3f, -56.2f, 125.5f, -125.5f, 125.5f)
                lineTo(144f, 480f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(146.5f, 0f)
                curveToRelative(34f, 0f, 61.5f, -27.5f, 61.5f, -61.5f)
                curveToRelative(0f, -6.4f, -1f, -12.7f, -2.8f, -18.5f)
                close()
            }
        }.build()
        return _Strikethrough!!
    }

@Suppress("ObjectPropertyName")
private var _Strikethrough: ImageVector? = null
