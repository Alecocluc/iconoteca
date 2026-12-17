package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.WeightHanging: ImageVector
    get() {
        if (_WeightHanging != null) {
            return _WeightHanging!!
        }
        _WeightHanging = ImageVector.Builder(
            name = "WeightHanging",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 96f)
                arcToRelative(32f, 32f, 0f, true, true, 64f, 0f)
                arcToRelative(32f, 32f, 0f, true, true, -64f, 0f)
                close()
                moveToRelative(122.5f, 32f)
                curveToRelative(3.5f, -10f, 5.5f, -20.8f, 5.5f, -32f)
                curveToRelative(0f, -53f, -43f, -96f, -96f, -96f)
                reflectiveCurveToRelative(-96f, 43f, -96f, 96f)
                curveToRelative(0f, 11.2f, 1.9f, 22f, 5.5f, 32f)
                lineToRelative(-21.8f, 0f)
                curveToRelative(-28.3f, 0f, -53.2f, 18.5f, -61.3f, 45.6f)
                lineTo(2.4f, 440.2f)
                curveTo(0.8f, 445.4f, 0f, 450.8f, 0f, 456.2f)
                curveTo(0f, 487f, 25f, 512f, 55.8f, 512f)
                lineToRelative(400.4f, 0f)
                curveToRelative(30.8f, 0f, 55.8f, -25f, 55.8f, -55.8f)
                curveToRelative(0f, -5.4f, -0.8f, -10.8f, -2.4f, -16f)
                lineToRelative(-80f, -266.5f)
                curveToRelative(-8.1f, -27.1f, -33f, -45.6f, -61.3f, -45.6f)
                lineToRelative(-21.8f, 0f)
                close()
            }
        }.build()
        return _WeightHanging!!
    }

@Suppress("ObjectPropertyName")
private var _WeightHanging: ImageVector? = null
