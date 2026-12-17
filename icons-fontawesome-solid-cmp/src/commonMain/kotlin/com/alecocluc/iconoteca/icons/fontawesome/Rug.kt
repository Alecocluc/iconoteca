package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Rug: ImageVector
    get() {
        if (_Rug != null) {
            return _Rug!!
        }
        _Rug = ImageVector.Builder(
            name = "Rug",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 64f)
                lineToRelative(56f, 0f)
                lineToRelative(0f, 384f)
                lineToRelative(-56f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                lineToRelative(8f, 0f)
                lineToRelative(0f, -40f)
                lineToRelative(-8f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                lineToRelative(8f, 0f)
                lineToRelative(0f, -32f)
                lineToRelative(-8f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                lineToRelative(8f, 0f)
                lineToRelative(0f, -32f)
                lineToRelative(-8f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                lineToRelative(8f, 0f)
                lineToRelative(0f, -40f)
                lineToRelative(-8f, 0f)
                curveTo(10.7f, 112f, 0f, 101.3f, 0f, 88f)
                reflectiveCurveTo(10.7f, 64f, 24f, 64f)
                close()
                moveToRelative(104f, 0f)
                lineToRelative(320f, 0f)
                lineToRelative(0f, 384f)
                lineToRelative(-320f, 0f)
                lineToRelative(0f, -384f)
                close()
                moveTo(576f, 88f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                lineToRelative(-8f, 0f)
                lineToRelative(0f, 40f)
                lineToRelative(8f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineToRelative(-8f, 0f)
                lineToRelative(0f, 32f)
                lineToRelative(8f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineToRelative(-8f, 0f)
                lineToRelative(0f, 32f)
                lineToRelative(8f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineToRelative(-8f, 0f)
                lineToRelative(0f, 40f)
                lineToRelative(8f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineToRelative(-56f, 0f)
                lineToRelative(0f, -384f)
                lineToRelative(56f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                close()
            }
        }.build()
        return _Rug!!
    }

@Suppress("ObjectPropertyName")
private var _Rug: ImageVector? = null
