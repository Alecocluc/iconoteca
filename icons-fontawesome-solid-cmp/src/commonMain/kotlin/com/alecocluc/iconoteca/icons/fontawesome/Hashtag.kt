package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Hashtag: ImageVector
    get() {
        if (_Hashtag != null) {
            return _Hashtag!!
        }
        _Hashtag = ImageVector.Builder(
            name = "Hashtag",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(214.7f, 0.7f)
                curveToRelative(17.3f, 3.7f, 28.3f, 20.7f, 24.6f, 38f)
                lineToRelative(-19.1f, 89.3f)
                lineToRelative(126.5f, 0f)
                lineToRelative(22f, -102.7f)
                curveTo(372.4f, 8f, 389.4f, -3f, 406.7f, 0.7f)
                reflectiveCurveToRelative(28.3f, 20.7f, 24.6f, 38f)
                lineTo(412.2f, 128f)
                lineTo(480f, 128f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-81.6f, 0f)
                lineToRelative(-27.4f, 128f)
                lineToRelative(67.8f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-81.6f, 0f)
                lineToRelative(-22f, 102.7f)
                curveToRelative(-3.7f, 17.3f, -20.7f, 28.3f, -38f, 24.6f)
                reflectiveCurveToRelative(-28.3f, -20.7f, -24.6f, -38f)
                lineToRelative(19.1f, -89.3f)
                lineToRelative(-126.5f, 0f)
                lineToRelative(-22f, 102.7f)
                curveToRelative(-3.7f, 17.3f, -20.7f, 28.3f, -38f, 24.6f)
                reflectiveCurveToRelative(-28.3f, -20.7f, -24.6f, -38f)
                lineTo(99.8f, 384f)
                lineTo(32f, 384f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(81.6f, 0f)
                lineToRelative(27.4f, -128f)
                lineToRelative(-67.8f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                reflectiveCurveToRelative(14.3f, -32f, 32f, -32f)
                lineToRelative(81.6f, 0f)
                lineToRelative(22f, -102.7f)
                curveTo(180.4f, 8f, 197.4f, -3f, 214.7f, 0.7f)
                close()
                moveTo(206.4f, 192f)
                lineToRelative(-27.4f, 128f)
                lineToRelative(126.5f, 0f)
                lineToRelative(27.4f, -128f)
                lineToRelative(-126.5f, 0f)
                close()
            }
        }.build()
        return _Hashtag!!
    }

@Suppress("ObjectPropertyName")
private var _Hashtag: ImageVector? = null
