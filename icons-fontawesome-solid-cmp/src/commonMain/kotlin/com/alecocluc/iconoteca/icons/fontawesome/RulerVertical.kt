package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.RulerVertical: ImageVector
    get() {
        if (_RulerVertical != null) {
            return _RulerVertical!!
        }
        _RulerVertical = ImageVector.Builder(
            name = "RulerVertical",
            defaultWidth = 256.dp,
            defaultHeight = 512.dp,
            viewportWidth = 256f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 16f)
                curveTo(0f, -10.5f, 21.5f, -32f, 48f, -32f)
                lineToRelative(160f, 0f)
                curveToRelative(26.5f, 0f, 48f, 21.5f, 48f, 48f)
                lineToRelative(0f, 24f)
                lineToRelative(-104f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(104f, 0f)
                lineToRelative(0f, 48f)
                lineToRelative(-72f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(72f, 0f)
                lineToRelative(0f, 48f)
                lineToRelative(-104f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(104f, 0f)
                lineToRelative(0f, 48f)
                lineToRelative(-72f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(72f, 0f)
                lineToRelative(0f, 48f)
                lineToRelative(-104f, 0f)
                curveToRelative(-13.3f, 0f, -24f, 10.7f, -24f, 24f)
                reflectiveCurveToRelative(10.7f, 24f, 24f, 24f)
                lineToRelative(104f, 0f)
                lineToRelative(0f, 24f)
                curveToRelative(0f, 26.5f, -21.5f, 48f, -48f, 48f)
                lineTo(48f, 544f)
                curveToRelative(-26.5f, 0f, -48f, -21.5f, -48f, -48f)
                lineTo(0f, 16f)
                close()
            }
        }.build()
        return _RulerVertical!!
    }

@Suppress("ObjectPropertyName")
private var _RulerVertical: ImageVector? = null
