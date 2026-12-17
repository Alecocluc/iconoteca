package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Cat: ImageVector
    get() {
        if (_Cat != null) {
            return _Cat!!
        }
        _Cat = ImageVector.Builder(
            name = "Cat",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 96f)
                curveToRelative(53f, 0f, 96f, 43f, 96f, 96f)
                lineToRelative(0f, 85.8f)
                curveToRelative(29.7f, -44.7f, 77.8f, -76.2f, 133.4f, -84f)
                curveToRelative(25.6f, 60f, 85.2f, 102.1f, 154.6f, 102.1f)
                curveToRelative(10.9f, 0f, 21.6f, -1.1f, 32f, -3.1f)
                lineTo(480f, 480f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -140.8f)
                lineToRelative(-136f, 108.8f)
                lineToRelative(56f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                reflectiveCurveToRelative(-14.3f, 32f, -32f, 32f)
                lineToRelative(-144f, 0f)
                curveToRelative(-53f, 0f, -96f, -43f, -96f, -96f)
                lineToRelative(0f, -224f)
                curveToRelative(0f, -16.6f, -12.6f, -30.2f, -28.7f, -31.8f)
                lineToRelative(-6.6f, -0.3f)
                curveTo(44.6f, 158.2f, 32f, 144.6f, 32f, 128f)
                curveTo(32f, 110.3f, 46.3f, 96f, 64f, 96f)
                close()
                moveTo(533.8f, 3.2f)
                curveTo(544.2f, -5.5f, 560f, 1.9f, 560f, 15.5f)
                lineTo(560f, 128f)
                curveToRelative(0f, 61.9f, -50.1f, 112f, -112f, 112f)
                reflectiveCurveTo(336f, 189.9f, 336f, 128f)
                lineToRelative(0f, -112.5f)
                curveToRelative(0f, -13.6f, 15.8f, -21f, 26.2f, -12.3f)
                lineTo(416f, 48f)
                lineTo(480f, 48f)
                lineTo(533.8f, 3.2f)
                close()
                moveTo(400f, 108f)
                arcToRelative(20f, 20f, 0f, true, false, 0f, 40f)
                arcToRelative(20f, 20f, 0f, true, false, 0f, -40f)
                close()
                moveToRelative(96f, 0f)
                arcToRelative(20f, 20f, 0f, true, false, 0f, 40f)
                arcToRelative(20f, 20f, 0f, true, false, 0f, -40f)
                close()
            }
        }.build()
        return _Cat!!
    }

@Suppress("ObjectPropertyName")
private var _Cat: ImageVector? = null
