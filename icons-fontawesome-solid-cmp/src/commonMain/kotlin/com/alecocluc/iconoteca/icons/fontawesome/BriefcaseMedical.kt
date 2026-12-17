package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.BriefcaseMedical: ImageVector
    get() {
        if (_BriefcaseMedical != null) {
            return _BriefcaseMedical!!
        }
        _BriefcaseMedical = ImageVector.Builder(
            name = "BriefcaseMedical",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(200f, 48f)
                lineToRelative(112f, 0f)
                curveToRelative(4.4f, 0f, 8f, 3.6f, 8f, 8f)
                lineToRelative(0f, 40f)
                lineToRelative(-128f, 0f)
                lineToRelative(0f, -40f)
                curveToRelative(0f, -4.4f, 3.6f, -8f, 8f, -8f)
                close()
                moveToRelative(-56f, 8f)
                lineToRelative(0f, 40f)
                lineToRelative(-80f, 0f)
                curveTo(28.7f, 96f, 0f, 124.7f, 0f, 160f)
                lineTo(0f, 416f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(384f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -256f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineToRelative(-80f, 0f)
                lineToRelative(0f, -40f)
                curveToRelative(0f, -30.9f, -25.1f, -56f, -56f, -56f)
                lineTo(200f, 0f)
                curveToRelative(-30.9f, 0f, -56f, 25.1f, -56f, 56f)
                close()
                moveToRelative(80f, 160f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                lineToRelative(32f, 0f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 40f)
                lineToRelative(40f, 0f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                lineToRelative(-40f, 0f)
                lineToRelative(0f, 40f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                lineToRelative(-32f, 0f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -40f)
                lineToRelative(-40f, 0f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                lineToRelative(40f, 0f)
                lineToRelative(0f, -40f)
                close()
            }
        }.build()
        return _BriefcaseMedical!!
    }

@Suppress("ObjectPropertyName")
private var _BriefcaseMedical: ImageVector? = null
