package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.RectangleAd: ImageVector
    get() {
        if (_RectangleAd != null) {
            return _RectangleAd!!
        }
        _RectangleAd = ImageVector.Builder(
            name = "RectangleAd",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 64f)
                curveTo(28.7f, 64f, 0f, 92.7f, 0f, 128f)
                lineTo(0f, 384f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(384f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -256f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 64f)
                close()
                moveTo(416f, 184f)
                lineToRelative(0f, 144f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                curveToRelative(-7.1f, 0f, -13.5f, -3.1f, -17.9f, -8f)
                curveToRelative(-10.2f, 5.1f, -21.8f, 8f, -34.1f, 8f)
                curveToRelative(-42f, 0f, -76f, -34f, -76f, -76f)
                reflectiveCurveToRelative(34f, -76f, 76f, -76f)
                curveToRelative(9.9f, 0f, 19.3f, 1.9f, 28f, 5.3f)
                lineToRelative(0f, -21.3f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                reflectiveCurveToRelative(24f, 10.7f, 24f, 24f)
                close()
                moveToRelative(-48f, 92f)
                arcToRelative(28f, 28f, 0f, true, false, -56f, 0f)
                arcToRelative(28f, 28f, 0f, true, false, 56f, 0f)
                close()
                moveTo(160f, 208f)
                curveToRelative(-8.8f, 0f, -16f, 7.2f, -16f, 16f)
                lineToRelative(0f, 32f)
                lineToRelative(48f, 0f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -8.8f, -7.2f, -16f, -16f, -16f)
                lineToRelative(-16f, 0f)
                close()
                moveToRelative(32f, 96f)
                lineToRelative(-48f, 0f)
                lineToRelative(0f, 24f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -104f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                lineToRelative(16f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 104f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -24f)
                close()
            }
        }.build()
        return _RectangleAd!!
    }

@Suppress("ObjectPropertyName")
private var _RectangleAd: ImageVector? = null
