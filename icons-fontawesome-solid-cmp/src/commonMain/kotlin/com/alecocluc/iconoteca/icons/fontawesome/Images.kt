package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Images: ImageVector
    get() {
        if (_Images != null) {
            return _Images!!
        }
        _Images = ImageVector.Builder(
            name = "Images",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(96f, 96f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                lineToRelative(320f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 256f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineToRelative(-320f, 0f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(96f, 96f)
                close()
                moveTo(24f, 128f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                lineToRelative(0f, 296f)
                curveToRelative(0f, 8.8f, 7.2f, 16f, 16f, 16f)
                lineToRelative(360f, 0f)
                curveToRelative(13.3f, 0f, 24f, 10.7f, 24f, 24f)
                reflectiveCurveToRelative(-10.7f, 24f, -24f, 24f)
                lineTo(64f, 512f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 152f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                close()
                moveToRelative(168f, 32f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, -64f)
                arcToRelative(32f, 32f, 0f, true, false, 0f, 64f)
                close()
                moveToRelative(196.5f, 11.5f)
                curveToRelative(-4.4f, -7.1f, -12.1f, -11.5f, -20.5f, -11.5f)
                reflectiveCurveToRelative(-16.1f, 4.4f, -20.5f, 11.5f)
                lineToRelative(-56.3f, 92.1f)
                lineToRelative(-24.5f, -30.6f)
                curveToRelative(-4.6f, -5.7f, -11.4f, -9f, -18.7f, -9f)
                reflectiveCurveToRelative(-14.2f, 3.3f, -18.7f, 9f)
                lineToRelative(-64f, 80f)
                curveToRelative(-5.8f, 7.2f, -6.9f, 17.1f, -2.9f, 25.4f)
                reflectiveCurveTo(174.8f, 352f, 184f, 352f)
                lineToRelative(272f, 0f)
                curveToRelative(8.7f, 0f, 16.7f, -4.7f, 20.9f, -12.3f)
                reflectiveCurveToRelative(4.1f, -16.8f, -0.5f, -24.3f)
                lineToRelative(-88f, -144f)
                close()
            }
        }.build()
        return _Images!!
    }

@Suppress("ObjectPropertyName")
private var _Images: ImageVector? = null
