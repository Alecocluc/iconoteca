package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Gift: ImageVector
    get() {
        if (_Gift != null) {
            return _Gift!!
        }
        _Gift = ImageVector.Builder(
            name = "Gift",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(321.5f, 68.8f)
                curveTo(329.1f, 55.9f, 342.9f, 48f, 357.8f, 48f)
                lineToRelative(2.2f, 0f)
                curveToRelative(22.1f, 0f, 40f, 17.9f, 40f, 40f)
                reflectiveCurveToRelative(-17.9f, 40f, -40f, 40f)
                lineToRelative(-73.3f, 0f)
                lineToRelative(34.8f, -59.2f)
                close()
                moveToRelative(-131f, 0f)
                lineToRelative(34.8f, 59.2f)
                lineToRelative(-73.3f, 0f)
                curveToRelative(-22.1f, 0f, -40f, -17.9f, -40f, -40f)
                reflectiveCurveToRelative(17.9f, -40f, 40f, -40f)
                lineToRelative(2.2f, 0f)
                curveToRelative(14.9f, 0f, 28.8f, 7.9f, 36.3f, 20.8f)
                close()
                moveToRelative(89.6f, -24.3f)
                lineToRelative(-24.1f, 41f)
                lineToRelative(-24.1f, -41f)
                curveTo(215.7f, 16.9f, 186.1f, 0f, 154.2f, 0f)
                lineTo(152f, 0f)
                curveToRelative(-48.6f, 0f, -88f, 39.4f, -88f, 88f)
                curveToRelative(0f, 14.4f, 3.5f, 28f, 9.6f, 40f)
                lineTo(32f, 128f)
                curveToRelative(-17.7f, 0f, -32f, 14.3f, -32f, 32f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(448f, 0f)
                curveToRelative(17.7f, 0f, 32f, -14.3f, 32f, -32f)
                lineToRelative(0f, -32f)
                curveToRelative(0f, -17.7f, -14.3f, -32f, -32f, -32f)
                lineToRelative(-41.6f, 0f)
                curveToRelative(6.1f, -12f, 9.6f, -25.6f, 9.6f, -40f)
                curveToRelative(0f, -48.6f, -39.4f, -88f, -88f, -88f)
                lineToRelative(-2.2f, 0f)
                curveToRelative(-31.9f, 0f, -61.5f, 16.9f, -77.7f, 44.4f)
                close()
                moveTo(480f, 272f)
                lineToRelative(-200f, 0f)
                lineToRelative(0f, 208f)
                lineToRelative(136f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -144f)
                close()
                moveToRelative(-248f, 0f)
                lineToRelative(-200f, 0f)
                lineToRelative(0f, 144f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(136f, 0f)
                lineToRelative(0f, -208f)
                close()
            }
        }.build()
        return _Gift!!
    }

@Suppress("ObjectPropertyName")
private var _Gift: ImageVector? = null
