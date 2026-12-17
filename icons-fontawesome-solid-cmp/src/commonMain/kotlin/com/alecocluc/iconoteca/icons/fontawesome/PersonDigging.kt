package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PersonDigging: ImageVector
    get() {
        if (_PersonDigging != null) {
            return _PersonDigging!!
        }
        _PersonDigging = ImageVector.Builder(
            name = "PersonDigging",
            defaultWidth = 576.dp,
            defaultHeight = 512.dp,
            viewportWidth = 576f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(208f, 40f)
                arcToRelative(56f, 56f, 0f, true, true, 112f, 0f)
                arcToRelative(56f, 56f, 0f, true, true, -112f, 0f)
                close()
                moveTo(10.5f, 181.3f)
                curveToRelative(5.9f, -11.9f, 20.3f, -16.7f, 32.2f, -10.7f)
                lineToRelative(24.6f, 12.3f)
                lineToRelative(12.2f, -20.4f)
                curveToRelative(18.9f, -31.5f, 53.2f, -50.5f, 89.6f, -50.5f)
                curveToRelative(46.2f, 0f, 87.7f, 30.5f, 100.5f, 75.4f)
                lineToRelative(32.2f, 112.7f)
                lineToRelative(92.9f, 46.4f)
                lineToRelative(25.8f, -43f)
                curveToRelative(5.8f, -9.6f, 16.2f, -15.5f, 27.4f, -15.5f)
                reflectiveCurveToRelative(21.7f, 5.9f, 27.4f, 15.5f)
                lineToRelative(96f, 160f)
                curveToRelative(5.9f, 9.9f, 6.1f, 22.2f, 0.4f, 32.2f)
                reflectiveCurveTo(555.5f, 512f, 544f, 512f)
                lineToRelative(-192f, 0f)
                curveToRelative(-11.5f, 0f, -22.2f, -6.2f, -27.8f, -16.2f)
                reflectiveCurveToRelative(-5.5f, -22.3f, 0.4f, -32.2f)
                lineTo(370f, 387.8f)
                lineTo(21.3f, 213.5f)
                curveToRelative(-11.9f, -5.9f, -16.7f, -20.3f, -10.7f, -32.2f)
                close()
                moveTo(94.3f, 307.4f)
                lineToRelative(112f, 56f)
                curveToRelative(10.8f, 5.4f, 17.7f, 16.5f, 17.7f, 28.6f)
                lineToRelative(0f, 88f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                reflectiveCurveToRelative(-32f, -14.3f, -32f, -32f)
                lineToRelative(0f, -68.2f)
                lineToRelative(-61.3f, -30.7f)
                lineToRelative(-36.3f, 109f)
                curveToRelative(-5.6f, 16.8f, -23.7f, 25.8f, -40.5f, 20.2f)
                reflectiveCurveTo(-3.9f, 486.6f, 1.7f, 469.9f)
                lineToRelative(48f, -144f)
                curveToRelative(2.9f, -8.8f, 9.5f, -15.9f, 18.1f, -19.4f)
                reflectiveCurveToRelative(18.3f, -3.2f, 26.6f, 0.9f)
                close()
            }
        }.build()
        return _PersonDigging!!
    }

@Suppress("ObjectPropertyName")
private var _PersonDigging: ImageVector? = null
