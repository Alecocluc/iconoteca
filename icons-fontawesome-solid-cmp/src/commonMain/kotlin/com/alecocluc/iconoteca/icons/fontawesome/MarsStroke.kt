package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.MarsStroke: ImageVector
    get() {
        if (_MarsStroke != null) {
            return _MarsStroke!!
        }
        _MarsStroke = ImageVector.Builder(
            name = "MarsStroke",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(416f, -32f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                reflectiveCurveToRelative(14.3f, 32f, 32f, 32f)
                lineToRelative(50.7f, 0f)
                lineToRelative(-58.7f, 58.7f)
                lineToRelative(-17.4f, -17.4f)
                curveToRelative(-12.5f, -12.5f, -32.8f, -12.5f, -45.3f, 0f)
                reflectiveCurveToRelative(-12.5f, 32.8f, 0f, 45.3f)
                lineToRelative(17.4f, 17.4f)
                lineToRelative(-23f, 23f)
                curveToRelative(-28.4f, -19.5f, -62.7f, -31f, -99.8f, -31f)
                curveToRelative(-97.2f, 0f, -176f, 78.8f, -176f, 176f)
                reflectiveCurveToRelative(78.8f, 176f, 176f, 176f)
                reflectiveCurveToRelative(176f, -78.8f, 176f, -176f)
                curveToRelative(0f, -37f, -11.4f, -71.4f, -31f, -99.8f)
                lineToRelative(23f, -23f)
                lineToRelative(17.4f, 17.4f)
                curveToRelative(12.5f, 12.5f, 32.8f, 12.5f, 45.3f, 0f)
                reflectiveCurveToRelative(12.5f, -32.8f, 0f, -45.3f)
                lineTo(453.3f, 136f)
                lineTo(512f, 77.3f)
                lineTo(512f, 128f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineTo(576f, 0f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineTo(416f, -32f)
                close()
                moveTo(128f, 304f)
                arcToRelative(112f, 112f, 0f, true, true, 224f, 0f)
                arcToRelative(112f, 112f, 0f, true, true, -224f, 0f)
                close()
            }
        }.build()
        return _MarsStroke!!
    }

@Suppress("ObjectPropertyName")
private var _MarsStroke: ImageVector? = null
