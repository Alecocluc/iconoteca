package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Guitar: ImageVector
    get() {
        if (_Guitar != null) {
            return _Guitar!!
        }
        _Guitar = ImageVector.Builder(
            name = "Guitar",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(465f, 7f)
                curveToRelative(-9.4f, -9.4f, -24.6f, -9.4f, -33.9f, 0f)
                lineTo(383f, 55f)
                curveToRelative(-2.4f, 2.4f, -4.3f, 5.3f, -5.5f, 8.5f)
                lineToRelative(-15.4f, 41f)
                lineToRelative(-77.5f, 77.6f)
                curveToRelative(-45.1f, -29.4f, -99.3f, -30.2f, -131f, 1.6f)
                curveToRelative(-11f, 11f, -18f, 24.6f, -21.4f, 39.6f)
                curveToRelative(-3.7f, 16.6f, -19.1f, 30.7f, -36.1f, 31.6f)
                curveToRelative(-25.6f, 1.3f, -49.3f, 10.7f, -67.3f, 28.6f)
                curveToRelative(-44.8f, 44.8f, -36.4f, 125.8f, 18.7f, 180.9f)
                reflectiveCurveTo(183.6f, 528f, 228.4f, 483.2f)
                curveToRelative(17.9f, -17.9f, 27.4f, -41.7f, 28.6f, -67.3f)
                curveToRelative(0.9f, -17f, 15f, -32.3f, 31.6f, -36.1f)
                curveToRelative(15f, -3.4f, 28.6f, -10.5f, 39.6f, -21.4f)
                curveToRelative(31.8f, -31.8f, 31f, -85.9f, 1.6f, -131f)
                lineToRelative(77.6f, -77.6f)
                lineToRelative(41f, -15.4f)
                curveToRelative(3.2f, -1.2f, 6.1f, -3.1f, 8.5f, -5.5f)
                lineToRelative(48f, -48f)
                curveToRelative(9.4f, -9.4f, 9.4f, -24.6f, 0f, -33.9f)
                lineTo(465f, 7f)
                close()
                moveTo(208f, 256f)
                arcToRelative(48f, 48f, 0f, true, true, 0f, 96f)
                arcToRelative(48f, 48f, 0f, true, true, 0f, -96f)
                close()
            }
        }.build()
        return _Guitar!!
    }

@Suppress("ObjectPropertyName")
private var _Guitar: ImageVector? = null
