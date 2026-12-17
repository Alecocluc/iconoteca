package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.ToiletPortable: ImageVector
    get() {
        if (_ToiletPortable != null) {
            return _ToiletPortable!!
        }
        _ToiletPortable = ImageVector.Builder(
            name = "ToiletPortable",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 64f)
                lineToRelative(0f, 16f)
                lineToRelative(320f, 0f)
                lineToRelative(0f, -16f)
                curveToRelative(0f, -35.3f, -28.7f, -64f, -64f, -64f)
                lineTo(64f, 0f)
                curveTo(28.7f, 0f, 0f, 28.7f, 0f, 64f)
                close()
                moveToRelative(24f, 64f)
                lineTo(0f, 128f)
                lineTo(0f, 488f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -8f)
                lineToRelative(224f, 0f)
                lineToRelative(0f, 8f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                reflectiveCurveToRelative(24f, -10.7f, 24f, -24f)
                lineToRelative(0f, -360f)
                lineToRelative(-296f, 0f)
                close()
                moveToRelative(224f, 96f)
                lineToRelative(24f, 0f)
                lineToRelative(0f, 96f)
                lineToRelative(-24f, 0f)
                curveToRelative(-13.3f, 0f, -24f, -10.7f, -24f, -24f)
                lineToRelative(0f, -48f)
                curveToRelative(0f, -13.3f, 10.7f, -24f, 24f, -24f)
                close()
            }
        }.build()
        return _ToiletPortable!!
    }

@Suppress("ObjectPropertyName")
private var _ToiletPortable: ImageVector? = null
