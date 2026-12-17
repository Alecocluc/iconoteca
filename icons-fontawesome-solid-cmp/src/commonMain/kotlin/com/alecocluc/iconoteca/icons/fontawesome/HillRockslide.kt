package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.HillRockslide: ImageVector
    get() {
        if (_HillRockslide != null) {
            return _HillRockslide!!
        }
        _HillRockslide = ImageVector.Builder(
            name = "HillRockslide",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(252.4f, 103.8f)
                lineToRelative(27f, 48f)
                curveToRelative(2.8f, 5f, 8.2f, 8.2f, 13.9f, 8.2f)
                lineToRelative(53.3f, 0f)
                curveToRelative(5.8f, 0f, 11.1f, -3.1f, 13.9f, -8.2f)
                lineToRelative(27f, -48f)
                curveToRelative(2.7f, -4.9f, 2.7f, -10.8f, 0f, -15.7f)
                lineToRelative(-27f, -48f)
                curveToRelative(-2.8f, -5f, -8.2f, -8.2f, -13.9f, -8.2f)
                lineToRelative(-53.3f, 0f)
                curveToRelative(-5.8f, 0f, -11.1f, 3.1f, -13.9f, 8.2f)
                lineToRelative(-27f, 48f)
                curveToRelative(-2.7f, 4.9f, -2.7f, 10.8f, 0f, 15.7f)
                close()
                moveTo(68.3f, 87f)
                curveTo(43.1f, 61.8f, 0f, 79.7f, 0f, 115.3f)
                lineTo(0f, 432f)
                curveToRelative(0f, 44.2f, 35.8f, 80f, 80f, 80f)
                lineToRelative(316.7f, 0f)
                curveToRelative(35.6f, 0f, 53.5f, -43.1f, 28.3f, -68.3f)
                lineTo(68.3f, 87f)
                close()
                moveTo(504.2f, 403.6f)
                curveToRelative(4.9f, 2.7f, 10.8f, 2.7f, 15.7f, 0f)
                lineToRelative(48f, -27f)
                curveToRelative(5f, -2.8f, 8.2f, -8.2f, 8.2f, -13.9f)
                lineToRelative(0f, -53.3f)
                curveToRelative(0f, -5.8f, -3.1f, -11.1f, -8.2f, -13.9f)
                lineToRelative(-48f, -27f)
                curveToRelative(-4.9f, -2.7f, -10.8f, -2.7f, -15.7f, 0f)
                lineToRelative(-48f, 27f)
                curveToRelative(-5f, 2.8f, -8.2f, 8.2f, -8.2f, 13.9f)
                lineToRelative(0f, 53.3f)
                curveToRelative(0f, 5.8f, 3.1f, 11.1f, 8.2f, 13.9f)
                lineToRelative(48f, 27f)
                close()
                moveTo(192f, 64f)
                arcToRelative(32f, 32f, 0f, true, false, -64f, 0f)
                arcToRelative(32f, 32f, 0f, true, false, 64f, 0f)
                close()
                moveTo(384f, 288f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                close()
            }
        }.build()
        return _HillRockslide!!
    }

@Suppress("ObjectPropertyName")
private var _HillRockslide: ImageVector? = null
