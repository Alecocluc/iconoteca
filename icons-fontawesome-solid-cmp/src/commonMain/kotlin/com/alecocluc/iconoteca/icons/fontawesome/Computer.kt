package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Computer: ImageVector
    get() {
        if (_Computer != null) {
            return _Computer!!
        }
        _Computer = ImageVector.Builder(
            name = "Computer",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(348.8f, 32f)
                curveTo(340.7f, 46.1f, 336f, 62.5f, 336f, 80f)
                lineToRelative(0f, 16f)
                lineToRelative(-272f, 0f)
                lineToRelative(0f, 224f)
                lineToRelative(272f, 0f)
                lineToRelative(0f, 64f)
                lineToRelative(-272f, 0f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineTo(0f, 96f)
                curveTo(0f, 60.7f, 28.7f, 32f, 64f, 32f)
                lineToRelative(284.8f, 0f)
                close()
                moveTo(336f, 432f)
                curveToRelative(0f, 17.5f, 4.7f, 33.9f, 12.8f, 48f)
                lineTo(120f, 480f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                reflectiveCurveToRelative(10.7f, -24f, 24f, -24f)
                lineToRelative(216f, 0f)
                close()
                moveTo(432f, 32f)
                lineToRelative(96f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 352f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineToRelative(-96f, 0f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineToRelative(0f, -352f)
                curveToRelative(0f, -26.5f, 21.5f, -48f, 48f, -48f)
                close()
                moveToRelative(24f, 64f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(48f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-48f, 0f)
                close()
                moveToRelative(0f, 96f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(48f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-48f, 0f)
                close()
                moveToRelative(56f, 144f)
                arcToRelative(32f, 32f, 0f, true, false, -64f, 0f)
                arcToRelative(32f, 32f, 0f, true, false, 64f, 0f)
                close()
            }
        }.build()
        return _Computer!!
    }

@Suppress("ObjectPropertyName")
private var _Computer: ImageVector? = null
