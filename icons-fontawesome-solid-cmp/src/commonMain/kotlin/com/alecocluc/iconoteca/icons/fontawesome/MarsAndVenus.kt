package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.MarsAndVenus: ImageVector
    get() {
        if (_MarsAndVenus != null) {
            return _MarsAndVenus!!
        }
        _MarsAndVenus = ImageVector.Builder(
            name = "MarsAndVenus",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(368f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(112f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 112f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -34.7f)
                lineToRelative(-63f, 63f)
                curveToRelative(19.5f, 28.4f, 31f, 62.7f, 31f, 99.8f)
                curveToRelative(0f, 86.3f, -62.1f, 158.1f, -144f, 173.1f)
                lineToRelative(0f, 34.9f)
                lineToRelative(32f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-32f, 0f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -32f)
                lineToRelative(-32f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, -34.9f)
                curveToRelative(-81.9f, -15f, -144f, -86.8f, -144f, -173.1f)
                curveToRelative(0f, -97.2f, 78.8f, -176f, 176f, -176f)
                curveToRelative(37f, 0f, 71.4f, 11.4f, 99.8f, 31f)
                lineToRelative(63f, -63f)
                lineToRelative(-34.7f, 0f)
                close()
                moveTo(352f, 208f)
                arcToRelative(112f, 112f, 0f, true, false, -224f, 0f)
                arcToRelative(112f, 112f, 0f, true, false, 224f, 0f)
                close()
            }
        }.build()
        return _MarsAndVenus!!
    }

@Suppress("ObjectPropertyName")
private var _MarsAndVenus: ImageVector? = null
