package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Font: ImageVector
    get() {
        if (_Font != null) {
            return _Font!!
        }
        _Font = ImageVector.Builder(
            name = "Font",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(285.1f, 50.7f)
                curveTo(279.9f, 39.3f, 268.5f, 32f, 256f, 32f)
                reflectiveCurveToRelative(-23.9f, 7.3f, -29.1f, 18.7f)
                lineTo(59.5f, 416f)
                lineTo(48f, 416f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(88f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-6.1f, 0f)
                lineToRelative(22f, -48f)
                lineToRelative(208.3f, 0f)
                lineToRelative(22f, 48f)
                lineToRelative(-6.1f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(88f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-11.5f, 0f)
                lineToRelative(-167.4f, -365.3f)
                close()
                moveTo(330.8f, 304f)
                lineTo(181.2f, 304f)
                lineTo(256f, 140.8f)
                lineTo(330.8f, 304f)
                close()
            }
        }.build()
        return _Font!!
    }

@Suppress("ObjectPropertyName")
private var _Font: ImageVector? = null
