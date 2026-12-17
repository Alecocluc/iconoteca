package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.Music: ImageVector
    get() {
        if (_Music != null) {
            return _Music!!
        }
        _Music = ImageVector.Builder(
            name = "Music",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(468f, 7f)
                curveToRelative(7.6f, 6.1f, 12f, 15.3f, 12f, 25f)
                lineToRelative(0f, 304f)
                curveToRelative(0f, 44.2f, -43f, 80f, -96f, 80f)
                reflectiveCurveToRelative(-96f, -35.8f, -96f, -80f)
                reflectiveCurveToRelative(43f, -80f, 96f, -80f)
                curveToRelative(11.2f, 0f, 22f, 1.6f, 32f, 4.6f)
                lineToRelative(0f, -116.7f)
                lineToRelative(-224f, 49.8f)
                lineToRelative(0f, 206.3f)
                curveToRelative(0f, 44.2f, -43f, 80f, -96f, 80f)
                reflectiveCurveToRelative(-96f, -35.8f, -96f, -80f)
                reflectiveCurveToRelative(43f, -80f, 96f, -80f)
                curveToRelative(11.2f, 0f, 22f, 1.6f, 32f, 4.6f)
                lineTo(128f, 96f)
                curveToRelative(0f, -15f, 10.4f, -28f, 25.1f, -31.2f)
                lineToRelative(288f, -64f)
                curveToRelative(9.5f, -2.1f, 19.4f, 0.2f, 27f, 6.3f)
                close()
            }
        }.build()
        return _Music!!
    }

@Suppress("ObjectPropertyName")
private var _Music: ImageVector? = null
