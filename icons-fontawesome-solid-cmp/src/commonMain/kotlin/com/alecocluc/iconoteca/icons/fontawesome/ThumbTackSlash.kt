package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ThumbTackSlash: ImageVector
    get() {
        if (_ThumbTackSlash != null) {
            return _ThumbTackSlash!!
        }
        _ThumbTackSlash = ImageVector.Builder(
            name = "ThumbTackSlash",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(41f, -24.9f)
                curveToRelative(-9.4f, -9.4f, -24.6f, -9.4f, -33.9f, 0f)
                reflectiveCurveTo(-2.3f, -0.3f, 7f, 9.1f)
                lineToRelative(528f, 528f)
                curveToRelative(9.4f, 9.4f, 24.6f, 9.4f, 33.9f, 0f)
                reflectiveCurveToRelative(9.4f, -24.6f, 0f, -33.9f)
                lineTo(417.8f, 352f)
                lineTo(448f, 352f)
                curveToRelative(10f, 0f, 19.5f, -4.7f, 25.5f, -12.7f)
                reflectiveCurveToRelative(8f, -18.4f, 5.2f, -28.1f)
                lineTo(475f, 297.8f)
                curveToRelative(-12.4f, -43.3f, -41f, -78.5f, -78.2f, -99.7f)
                lineTo(386.5f, 64f)
                lineTo(416f, 64f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveTo(433.7f, 0f, 416f, 0f)
                lineTo(160f, 0f)
                curveToRelative(-7.4f, 0f, -14.1f, 2.5f, -19.5f, 6.6f)
                lineTo(190.1f, 56.3f)
                lineTo(185.3f, 119.4f)
                lineTo(41f, -24.9f)
                close()
                moveTo(282.2f, 352f)
                lineTo(149.7f, 219.6f)
                curveToRelative(-22.7f, 20.5f, -39.8f, 47.4f, -48.7f, 78.3f)
                lineToRelative(-3.8f, 13.4f)
                curveToRelative(-2.8f, 9.7f, -0.8f, 20f, 5.2f, 28.1f)
                reflectiveCurveTo(118f, 352f, 128f, 352f)
                lineToRelative(154.2f, 0f)
                close()
                moveTo(256f, 512f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                reflectiveCurveToRelative(32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -112f)
                lineToRelative(-64f, 0f)
                lineToRelative(0f, 112f)
                close()
            }
        }.build()
        return _ThumbTackSlash!!
    }

@Suppress("ObjectPropertyName")
private var _ThumbTackSlash: ImageVector? = null
