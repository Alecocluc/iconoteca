package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Regular.Images: ImageVector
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
                moveTo(480f, 80f)
                curveToRelative(8.8f, 0f, 16f, 7.2f, 16f, 16f)
                lineToRelative(0f, 256f)
                curveToRelative(0f, 8.8f, -7.2f, 16f, -16f, 16f)
                lineToRelative(-320f, 0f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -256f)
                curveToRelative(0f, -8.8f, 7.2f, -16f, 16f, -16f)
                lineToRelative(320f, 0f)
                close()
                moveTo(160f, 32f)
                curveToRelative(-35.3f, 0f, -64f, 28.7f, -64f, 64f)
                lineToRelative(0f, 256f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(320f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -256f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(160f, 32f)
                close()
                moveToRelative(80f, 112f)
                arcToRelative(32f, 32f, 0f, true, false, -64f, 0f)
                arcToRelative(32f, 32f, 0f, true, false, 64f, 0f)
                close()
                moveToRelative(140.7f, 3.8f)
                curveToRelative(-4.3f, -7.3f, -12.2f, -11.8f, -20.7f, -11.8f)
                reflectiveCurveToRelative(-16.4f, 4.5f, -20.7f, 11.8f)
                lineToRelative(-46.5f, 79f)
                lineToRelative(-17.2f, -24.6f)
                curveToRelative(-4.5f, -6.4f, -11.8f, -10.2f, -19.7f, -10.2f)
                reflectiveCurveToRelative(-15.2f, 3.8f, -19.7f, 10.2f)
                lineToRelative(-56f, 80f)
                curveToRelative(-5.1f, 7.3f, -5.8f, 16.9f, -1.6f, 24.8f)
                reflectiveCurveTo(191.1f, 320f, 200f, 320f)
                lineToRelative(240f, 0f)
                curveToRelative(8.6f, 0f, 16.6f, -4.6f, 20.8f, -12.1f)
                reflectiveCurveToRelative(4.2f, -16.7f, -0.1f, -24.1f)
                lineToRelative(-80f, -136f)
                close()
                moveTo(48f, 152f)
                curveToRelative(0f, -13.3f, -10.7f, -24f, -24f, -24f)
                reflectiveCurveTo(0f, 138.7f, 0f, 152f)
                lineTo(0f, 448f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(360f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineTo(64f, 464f)
                curveToRelative(-8.8f, 0f, -16f, -7.2f, -16f, -16f)
                lineToRelative(0f, -296f)
                close()
            }
        }.build()
        return _Images!!
    }

@Suppress("ObjectPropertyName")
private var _Images: ImageVector? = null
