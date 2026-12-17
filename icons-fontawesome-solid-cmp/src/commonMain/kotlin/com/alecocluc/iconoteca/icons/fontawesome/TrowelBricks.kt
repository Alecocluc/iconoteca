package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.TrowelBricks: ImageVector
    get() {
        if (_TrowelBricks != null) {
            return _TrowelBricks!!
        }
        _TrowelBricks = ImageVector.Builder(
            name = "TrowelBricks",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 32f)
                curveToRelative(0f, -11.5f, -6.2f, -22.2f, -16.2f, -27.8f)
                reflectiveCurveToRelative(-22.3f, -5.5f, -32.2f, 0.4f)
                lineToRelative(-160f, 96f)
                curveTo(5.9f, 106.3f, 0f, 116.8f, 0f, 128f)
                reflectiveCurveToRelative(5.9f, 21.7f, 15.5f, 27.4f)
                lineToRelative(160f, 96f)
                curveToRelative(9.9f, 5.9f, 22.2f, 6.1f, 32.2f, 0.4f)
                reflectiveCurveTo(224f, 235.5f, 224f, 224f)
                lineToRelative(0f, -64f)
                lineToRelative(256f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                reflectiveCurveToRelative(-14.3f, -32f, -32f, -32f)
                lineToRelative(-256f, 0f)
                lineToRelative(0f, -64f)
                close()
                moveToRelative(96f, 192f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(160f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineToRelative(-160f, 0f)
                close()
                moveTo(0f, 416f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(96f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineToRelative(-96f, 0f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                close()
                moveToRelative(224f, -32f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(256f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -64f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineToRelative(-256f, 0f)
                close()
            }
        }.build()
        return _TrowelBricks!!
    }

@Suppress("ObjectPropertyName")
private var _TrowelBricks: ImageVector? = null
