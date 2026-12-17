package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.CalendarDays: ImageVector
    get() {
        if (_CalendarDays != null) {
            return _CalendarDays!!
        }
        _CalendarDays = ImageVector.Builder(
            name = "CalendarDays",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(120f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 40f)
                lineToRelative(160f, 0f)
                lineToRelative(0f, -40f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                reflectiveCurveToRelative(24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 40f)
                lineToRelative(32f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 288f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 480f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 128f)
                curveTo(0f, 92.7f, 28.7f, 64f, 64f, 64f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, -40f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                close()
                moveTo(384f, 432f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -64f)
                lineToRelative(-88f, 0f)
                lineToRelative(0f, 80f)
                lineToRelative(72f, 0f)
                close()
                moveToRelative(16f, -128f)
                lineToRelative(0f, -80f)
                lineToRelative(-88f, 0f)
                lineToRelative(0f, 80f)
                lineToRelative(88f, 0f)
                close()
                moveToRelative(-136f, 0f)
                lineToRelative(0f, -80f)
                lineToRelative(-80f, 0f)
                lineToRelative(0f, 80f)
                lineToRelative(80f, 0f)
                close()
                moveToRelative(-128f, 0f)
                lineToRelative(0f, -80f)
                lineToRelative(-88f, 0f)
                lineToRelative(0f, 80f)
                lineToRelative(88f, 0f)
                close()
                moveTo(48f, 352f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(72f, 0f)
                lineToRelative(0f, -80f)
                lineToRelative(-88f, 0f)
                close()
                moveToRelative(136f, 0f)
                lineToRelative(0f, 80f)
                lineToRelative(80f, 0f)
                lineToRelative(0f, -80f)
                lineToRelative(-80f, 0f)
                close()
                moveTo(120f, 112f)
                lineToRelative(-56f, 0f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 48f)
                lineToRelative(352f, 0f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                lineToRelative(-264f, 0f)
                close()
            }
        }.build()
        return _CalendarDays!!
    }

@Suppress("ObjectPropertyName")
private var _CalendarDays: ImageVector? = null
