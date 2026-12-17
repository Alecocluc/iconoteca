package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.ArrowAltCircleDown: ImageVector
    get() {
        if (_ArrowAltCircleDown != null) {
            return _ArrowAltCircleDown!!
        }
        _ArrowAltCircleDown = ImageVector.Builder(
            name = "ArrowAltCircleDown",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(256f, 464f)
                arcToRelative(208f, 208f, 0f, true, true, 0f, -416f)
                arcToRelative(208f, 208f, 0f, true, true, 0f, 416f)
                close()
                moveTo(256f, 0f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, 512f)
                arcToRelative(256f, 256f, 0f, true, false, 0f, -512f)
                close()
                moveTo(244.7f, 387.3f)
                curveToRelative(6.2f, 6.2f, 16.4f, 6.2f, 22.6f, 0f)
                lineToRelative(104f, -104f)
                curveToRelative(4.6f, -4.6f, 5.9f, -11.5f, 3.5f, -17.4f)
                reflectiveCurveTo(366.5f, 256f, 360f, 256f)
                lineToRelative(-72f, 0f)
                lineToRelative(0f, -104f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                lineToRelative(-16f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                lineToRelative(0f, 104f)
                lineToRelative(-72f, 0f)
                curveToRelative(-6.5f, 0f, -12.3f, 3.9f, -14.8f, 9.9f)
                reflectiveCurveToRelative(-1.1f, 12.9f, 3.5f, 17.4f)
                lineToRelative(104f, 104f)
                close()
            }
        }.build()
        return _ArrowAltCircleDown!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowAltCircleDown: ImageVector? = null
