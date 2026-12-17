package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.SuitcaseMedical: ImageVector
    get() {
        if (_SuitcaseMedical != null) {
            return _SuitcaseMedical!!
        }
        _SuitcaseMedical = ImageVector.Builder(
            name = "SuitcaseMedical",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 56f)
                lineToRelative(0f, 40f)
                lineToRelative(128f, 0f)
                lineToRelative(0f, -40f)
                curveToRelative(0f, -4.4f, -3.6f, -8f, -8f, -8f)
                lineTo(200f, 48f)
                curveToRelative(-4.4f, 0f, -8f, 3.6f, -8f, 8f)
                close()
                moveToRelative(-48f, 8f)
                lineToRelative(0f, -8f)
                curveToRelative(0f, -30.9f, 25.1f, -56f, 56f, -56f)
                lineTo(312f, 0f)
                curveToRelative(30.9f, 0f, 56f, 25.1f, 56f, 56f)
                lineToRelative(0f, 424f)
                lineToRelative(-224f, 0f)
                lineToRelative(0f, -416f)
                close()
                moveTo(96f, 176f)
                lineToRelative(0f, 304f)
                lineToRelative(-32f, 0f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 160f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, 80f)
                close()
                moveTo(416f, 480f)
                lineToRelative(0f, -384f)
                lineToRelative(32f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 256f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineToRelative(-32f, 0f)
                close()
                moveTo(244f, 208f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 36f)
                lineToRelative(-36f, 0f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 24f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(36f, 0f)
                lineToRelative(0f, 36f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(24f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -36f)
                lineToRelative(36f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -24f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                lineToRelative(-36f, 0f)
                lineToRelative(0f, -36f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                lineToRelative(-24f, 0f)
                close()
            }
        }.build()
        return _SuitcaseMedical!!
    }

@Suppress("ObjectPropertyName")
private var _SuitcaseMedical: ImageVector? = null
