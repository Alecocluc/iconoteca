package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ChalkboardTeacher: ImageVector
    get() {
        if (_ChalkboardTeacher != null) {
            return _ChalkboardTeacher!!
        }
        _ChalkboardTeacher = ImageVector.Builder(
            name = "ChalkboardTeacher",
            defaultWidth = 640.dp,
            defaultHeight = 512.dp,
            viewportWidth = 640f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 384f)
                curveToRelative(53f, 0f, 96f, 43f, 96f, 96f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineTo(32f, 512f)
                curveToRelative(-17.7f, 0f, -32f, -14.3f, -32f, -32f)
                curveToRelative(0f, -53f, 43f, -96f, 96f, -96f)
                lineToRelative(96f, 0f)
                close()
                moveTo(544f, 32f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 288f)
                curveToRelative(0f, 33.1f, -25.2f, 60.4f, -57.5f, 63.7f)
                lineToRelative(-6.5f, 0.3f)
                lineToRelative(-211.1f, 0f)
                curveToRelative(-5.1f, -24.2f, -16.3f, -46.1f, -32.1f, -64f)
                lineToRelative(51.2f, 0f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -17.7f, 14.3f, -32f, 32f, -32f)
                lineToRelative(96f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 32f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, -288f)
                lineToRelative(-352f, 0f)
                lineToRelative(0f, 57.3f)
                curveToRelative(-14.8f, -6f, -31f, -9.3f, -48f, -9.3f)
                curveToRelative(-5.4f, 0f, -10.8f, 0.3f, -16f, 1f)
                lineToRelative(0f, -49f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                lineToRelative(352f, 0f)
                close()
                moveTo(144f, 352f)
                arcToRelative(80f, 80f, 0f, true, true, 0f, -160f)
                arcToRelative(80f, 80f, 0f, true, true, 0f, 160f)
                close()
            }
        }.build()
        return _ChalkboardTeacher!!
    }

@Suppress("ObjectPropertyName")
private var _ChalkboardTeacher: ImageVector? = null
