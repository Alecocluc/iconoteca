package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Outlined.NearbyOff: ImageVector
    get() {
        if (_NearbyOff != null) {
            return _NearbyOff!!
        }
        _NearbyOff = ImageVector.Builder(
            name = "NearbyOff",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.41f, 13.42f)
                lineTo(18.83f, 16f)
                lineToRelative(-1.81f, -1.81f)
                lineTo(19.2f, 12f)
                lineTo(12f, 4.8f)
                lineTo(9.81f, 6.99f)
                lineTo(8f, 5.17f)
                lineToRelative(2.58f, -2.58f)
                curveToRelative(0.78f, -0.78f, 2.05f, -0.78f, 2.83f, 0f)
                lineToRelative(8f, 8f)
                curveToRelative(0.79f, 0.78f, 0.79f, 2.04f, 0f, 2.83f)
                close()
                moveToRelative(-0.22f, 7.77f)
                lineToRelative(-1.41f, 1.41f)
                lineTo(16f, 18.83f)
                lineToRelative(-2.58f, 2.58f)
                curveToRelative(-0.78f, 0.78f, -2.05f, 0.78f, -2.83f, 0f)
                lineToRelative(-8f, -8f)
                curveToRelative(-0.78f, -0.78f, -0.78f, -2.05f, 0f, -2.83f)
                lineTo(5.17f, 8f)
                lineTo(1.39f, 4.22f)
                lineTo(2.8f, 2.81f)
                lineToRelative(18.39f, 18.38f)
                close()
                moveToRelative(-7f, -4.17f)
                lineToRelative(-1.39f, -1.39f)
                lineToRelative(-0.8f, 0.8f)
                lineTo(7.58f, 12f)
                lineToRelative(0.8f, -0.8f)
                lineToRelative(-1.4f, -1.39f)
                lineTo(4.8f, 12f)
                lineToRelative(7.2f, 7.2f)
                lineToRelative(2.19f, -2.18f)
                close()
                moveTo(16.42f, 12f)
                lineTo(12f, 7.58f)
                lineToRelative(-0.8f, 0.8f)
                lineToRelative(4.42f, 4.42f)
                lineToRelative(0.8f, -0.8f)
                close()
            }
        }.build()
        return _NearbyOff!!
    }

@Suppress("ObjectPropertyName")
private var _NearbyOff: ImageVector? = null
