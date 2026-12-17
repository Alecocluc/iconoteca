package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ThumbTack: ImageVector
    get() {
        if (_ThumbTack != null) {
            return _ThumbTack!!
        }
        _ThumbTack = ImageVector.Builder(
            name = "ThumbTack",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 32f)
                curveTo(32f, 14.3f, 46.3f, 0f, 64f, 0f)
                lineTo(320f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-29.5f, 0f)
                lineToRelative(10.3f, 134.1f)
                curveToRelative(37.1f, 21.2f, 65.8f, 56.4f, 78.2f, 99.7f)
                lineToRelative(3.8f, 13.4f)
                curveToRelative(2.8f, 9.7f, 0.8f, 20f, -5.2f, 28.1f)
                reflectiveCurveTo(362f, 352f, 352f, 352f)
                lineTo(32f, 352f)
                curveToRelative(-10f, 0f, -19.5f, -4.7f, -25.5f, -12.7f)
                reflectiveCurveToRelative(-8f, -18.4f, -5.2f, -28.1f)
                lineTo(5f, 297.8f)
                curveToRelative(12.4f, -43.3f, 41f, -78.5f, 78.2f, -99.7f)
                lineTo(93.5f, 64f)
                lineTo(64f, 64f)
                curveTo(46.3f, 64f, 32f, 49.7f, 32f, 32f)
                close()
                moveTo(160f, 400f)
                lineToRelative(64f, 0f)
                lineToRelative(0f, 112f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -112f)
                close()
            }
        }.build()
        return _ThumbTack!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbTack: ImageVector? = null
