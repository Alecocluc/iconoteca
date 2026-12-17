package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Sign: ImageVector
    get() {
        if (_Sign != null) {
            return _Sign!!
        }
        _Sign = ImageVector.Builder(
            name = "Sign",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 32f)
                lineToRelative(352f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-352f, 0f)
                lineToRelative(0f, 352f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -352f)
                lineToRelative(-32f, 0f)
                curveTo(14.3f, 128f, 0f, 113.7f, 0f, 96f)
                reflectiveCurveTo(14.3f, 64f, 32f, 64f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, -32f)
                curveTo(64f, 14.3f, 78.3f, 0f, 96f, 0f)
                close()
                moveTo(208f, 176f)
                lineToRelative(240f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 144f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineToRelative(-240f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -144f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                close()
            }
        }.build()
        return _Sign!!
    }

@Suppress("ObjectPropertyName")
private var _Sign: ImageVector? = null
