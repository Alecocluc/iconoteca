package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.B: ImageVector
    get() {
        if (_B != null) {
            return _B!!
        }
        _B = ImageVector.Builder(
            name = "B",
            defaultWidth = 320.dp,
            defaultHeight = 512.dp,
            viewportWidth = 320f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 32f)
                curveTo(14.3f, 32f, 0f, 46.3f, 0f, 64f)
                lineTo(0f, 448f)
                curveToRelative(0f, 17.7f, 14.3f, 32f, 32f, 32f)
                lineToRelative(160f, 0f)
                curveToRelative(70.7f, 0f, 128f, -57.3f, 128f, -128f)
                curveToRelative(0f, -46.5f, -24.8f, -87.3f, -62f, -109.7f)
                curveToRelative(18.7f, -22.3f, 30f, -51f, 30f, -82.3f)
                curveToRelative(0f, -70.7f, -57.3f, -128f, -128f, -128f)
                lineTo(32f, 32f)
                close()
                moveTo(160f, 224f)
                lineToRelative(-96f, 0f)
                lineToRelative(0f, -128f)
                lineToRelative(96f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                reflectiveCurveToRelative(-28.7f, 64f, -64f, 64f)
                close()
                moveTo(64f, 288f)
                lineToRelative(128f, 0f)
                curveToRelative(35.3f, 0f, 64f, 28.7f, 64f, 64f)
                reflectiveCurveToRelative(-28.7f, 64f, -64f, 64f)
                lineToRelative(-128f, 0f)
                lineToRelative(0f, -128f)
                close()
            }
        }.build()
        return _B!!
    }

@Suppress("ObjectPropertyName")
private var _B: ImageVector? = null
