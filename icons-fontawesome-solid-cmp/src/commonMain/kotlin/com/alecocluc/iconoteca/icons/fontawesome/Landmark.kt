package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Landmark: ImageVector
    get() {
        if (_Landmark != null) {
            return _Landmark!!
        }
        _Landmark = ImageVector.Builder(
            name = "Landmark",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(238.7f, 5.1f)
                curveToRelative(10.5f, -6.8f, 24.1f, -6.8f, 34.6f, 0f)
                lineToRelative(224f, 144f)
                curveToRelative(11.9f, 7.7f, 17.4f, 22.3f, 13.4f, 35.9f)
                reflectiveCurveToRelative(-16.5f, 23f, -30.7f, 23f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, 208f)
                lineToRelative(51.2f, 38.4f)
                curveToRelative(8.1f, 6f, 12.8f, 15.5f, 12.8f, 25.6f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineTo(32f, 512f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                curveToRelative(0f, -10.1f, 4.7f, -19.6f, 12.8f, -25.6f)
                lineToRelative(51.2f, -38.4f)
                lineToRelative(0f, 0f)
                lineToRelative(0f, -208f)
                lineToRelative(-32f, 0f)
                curveToRelative(-14.2f, 0f, -26.7f, -9.4f, -30.7f, -23f)
                reflectiveCurveToRelative(1.5f, -28.3f, 13.4f, -35.9f)
                lineToRelative(224f, -144f)
                close()
                moveTo(336f, 208f)
                lineToRelative(0f, 208f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -208f)
                lineToRelative(-64f, 0f)
                close()
                moveTo(224f, 416f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -208f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, 208f)
                close()
                moveTo(112f, 208f)
                lineToRelative(0f, 208f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, -208f)
                lineToRelative(-64f, 0f)
                close()
            }
        }.build()
        return _Landmark!!
    }

@Suppress("ObjectPropertyName")
private var _Landmark: ImageVector? = null
