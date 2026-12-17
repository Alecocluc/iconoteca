package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ToiletsPortable: ImageVector
    get() {
        if (_ToiletsPortable != null) {
            return _ToiletsPortable!!
        }
        _ToiletsPortable = ImageVector.Builder(
            name = "ToiletsPortable",
            defaultWidth = 512.dp,
            defaultHeight = 512.dp,
            viewportWidth = 512f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(64f, 0f)
                lineToRelative(96f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 16f)
                lineToRelative(-224f, 0f)
                lineToRelative(0f, -16f)
                curveTo(0f, 28.7f, 28.7f, 0f, 64f, 0f)
                close()
                moveTo(0f, 128f)
                lineToRelative(224f, 0f)
                lineToRelative(0f, 360f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -8f)
                lineToRelative(-128f, 0f)
                lineToRelative(0f, 8f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveTo(0f, 501.3f, 0f, 488f)
                lineTo(0f, 128f)
                close()
                moveTo(128f, 248f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                lineToRelative(24f, 0f)
                lineToRelative(0f, -96f)
                lineToRelative(-24f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                close()
                moveTo(352f, 0f)
                lineToRelative(96f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                lineToRelative(0f, 16f)
                lineToRelative(-224f, 0f)
                lineToRelative(0f, -16f)
                curveToRelative(0f, -35.3f, 28.7f, -64f, 64f, -64f)
                close()
                moveTo(288f, 128f)
                lineToRelative(224f, 0f)
                lineToRelative(0f, 360f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -8f)
                lineToRelative(-128f, 0f)
                lineToRelative(0f, 8f)
                curveToRelative(0f, 13.3f, -10.7f, 24f, -24f, 24f)
                reflectiveCurveToRelative(-24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -360f)
                close()
                moveTo(416f, 248f)
                lineToRelative(0f, 48f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                lineToRelative(24f, 0f)
                lineToRelative(0f, -96f)
                lineToRelative(-24f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                close()
            }
        }.build()
        return _ToiletsPortable!!
    }

@Suppress("ObjectPropertyName")
private var _ToiletsPortable: ImageVector? = null
