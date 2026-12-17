package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.WeightScale: ImageVector
    get() {
        if (_WeightScale != null) {
            return _WeightScale!!
        }
        _WeightScale = ImageVector.Builder(
            name = "WeightScale",
            defaultWidth = 448.dp,
            defaultHeight = 512.dp,
            viewportWidth = 448f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(116.6f, 192f)
                curveToRelative(-3f, -10.1f, -4.6f, -20.9f, -4.6f, -32f)
                curveToRelative(0f, -61.9f, 50.1f, -112f, 112f, -112f)
                reflectiveCurveTo(336f, 98.1f, 336f, 160f)
                curveToRelative(0f, 11.1f, -1.6f, 21.9f, -4.6f, 32f)
                lineToRelative(-71f, 0f)
                lineToRelative(24.6f, -44.3f)
                curveToRelative(6.4f, -11.6f, 2.3f, -26.2f, -9.3f, -32.6f)
                reflectiveCurveToRelative(-26.2f, -2.3f, -32.6f, 9.3f)
                lineToRelative(-37.6f, 67.7f)
                lineToRelative(-88.8f, 0f)
                close()
                moveTo(128f, 32f)
                lineTo(64f, 32f)
                curveTo(28.7f, 32f, 0f, 60.7f, 0f, 96f)
                lineTo(0f, 416f)
                curveToRelative(0f, 35.3f, 28.7f, 64f, 64f, 64f)
                lineToRelative(320f, 0f)
                curveToRelative(35.3f, 0f, 64f, -28.7f, 64f, -64f)
                lineToRelative(0f, -320f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineToRelative(-64f, 0f)
                curveTo(293.3f, 11.9f, 260f, 0f, 224f, 0f)
                reflectiveCurveToRelative(-69.3f, 11.9f, -96f, 32f)
                close()
            }
        }.build()
        return _WeightScale!!
    }

@Suppress("ObjectPropertyName")
private var _WeightScale: ImageVector? = null
