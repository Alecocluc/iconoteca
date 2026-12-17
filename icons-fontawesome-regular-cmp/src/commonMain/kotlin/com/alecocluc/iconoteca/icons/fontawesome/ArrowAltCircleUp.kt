package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.ArrowAltCircleUp: ImageVector
    get() {
        if (_ArrowAltCircleUp != null) {
            return _ArrowAltCircleUp!!
        }
        _ArrowAltCircleUp = ImageVector.Builder(
            name = "ArrowAltCircleUp",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 48f)
                arcToRelative(208f, 208f, 0f, true, true, 0f, 416f)
                arcToRelative(208f, 208f, 0f, true, true, 0f, -416f)
                close()
                moveToRelative(0f, 464f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, -512f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, 512f)
                close()
                moveToRelative(11.3f, -387.3f)
                curveToRelative(-6.2f, -6.2f, -16.4f, -6.2f, -22.6f, 0f)
                lineToRelative(-104f, 104f)
                curveToRelative(-4.6f, 4.6f, -5.9f, 11.5f, -3.5f, 17.4f)
                reflectiveCurveToRelative(8.3f, 9.9f, 14.8f, 9.9f)
                lineToRelative(72f, 0f)
                lineToRelative(0f, 104f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                lineToRelative(16f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -104f)
                lineToRelative(72f, 0f)
                curveToRelative(6.5f, 0f, 12.3f, -3.9f, 14.8f, -9.9f)
                reflectiveCurveToRelative(1.1f, -12.9f, -3.5f, -17.4f)
                lineToRelative(-104f, -104f)
                close()
            }
        }.build()
        return _ArrowAltCircleUp!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowAltCircleUp: ImageVector? = null
