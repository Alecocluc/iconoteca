package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ArrowAltCircleRight: ImageVector
    get() {
        if (_ArrowAltCircleRight != null) {
            return _ArrowAltCircleRight!!
        }
        _ArrowAltCircleRight = ImageVector.Builder(
            name = "ArrowAltCircleRight",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 256f)
                arcToRelative(256f, 256f, 0f, true, false, 512f, 0f)
                arcToRelative(256f, 256f, 0f, true, false, -512f, 0f)
                close()
                moveToRelative(387.3f, 11.3f)
                lineToRelative(-104f, 104f)
                curveToRelative(-4.6f, 4.6f, -11.5f, 5.9f, -17.4f, 3.5f)
                reflectiveCurveTo(256f, 366.5f, 256f, 360f)
                lineToRelative(0f, -56f)
                lineToRelative(-96f, 0f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(96f, 0f)
                lineToRelative(0f, -56f)
                curveToRelative(0f, -6.5f, 3.9f, -12.3f, 9.9f, -14.8f)
                reflectiveCurveToRelative(12.9f, -1.1f, 17.4f, 3.5f)
                lineToRelative(104f, 104f)
                curveToRelative(6.2f, 6.2f, 6.2f, 16.4f, 0f, 22.6f)
                close()
            }
        }.build()
        return _ArrowAltCircleRight!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowAltCircleRight: ImageVector? = null
