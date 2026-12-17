package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.BoxesStacked: ImageVector
    get() {
        if (_BoxesStacked != null) {
            return _BoxesStacked!!
        }
        _BoxesStacked = ImageVector.Builder(
            name = "BoxesStacked",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 0f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(32f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -64f)
                lineToRelative(32f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 128f)
                curveToRelative(0f, 5.5f, -0.7f, 10.9f, -2f, 16f)
                lineToRelative(-252f, 0f)
                curveToRelative(-1.3f, -5.1f, -2f, -10.5f, -2f, -16f)
                lineToRelative(0f, -128f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                lineToRelative(32f, 0f)
                close()
                moveToRelative(96f, 512f)
                curveToRelative(-11.2f, 0f, -21.8f, -2.9f, -31f, -8f)
                curveToRelative(9.5f, -16.5f, 15f, -35.6f, 15f, -56f)
                lineToRelative(0f, -128f)
                curveToRelative(0f, -20.4f, -5.5f, -39.5f, -15f, -56f)
                curveToRelative(9.2f, -5.1f, 19.7f, -8f, 31f, -8f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(32f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -64f)
                lineToRelative(32f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 128f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineToRelative(-128f, 0f)
                close()
                moveTo(0f, 320f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                lineToRelative(32f, 0f)
                lineToRelative(0f, 64f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(32f, 0f)
                curveToRelative(8.8f, 0f, 16f, -7.2f, 16f, -16f)
                lineToRelative(0f, -64f)
                lineToRelative(32f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 128f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 512f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 320f)
                close()
            }
        }.build()
        return _BoxesStacked!!
    }

@Suppress("ObjectPropertyName")
private var _BoxesStacked: ImageVector? = null
