package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.FileMedicalAlt: ImageVector
    get() {
        if (_FileMedicalAlt != null) {
            return _FileMedicalAlt!!
        }
        _FileMedicalAlt = ImageVector.Builder(
            name = "FileMedicalAlt",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 64f)
                curveTo(0f, 28.7f, 28.7f, 0f, 64f, 0f)
                lineTo(213.5f, 0f)
                curveToRelative(17f, 0f, 33.3f, 6.7f, 45.3f, 18.7f)
                lineTo(365.3f, 125.3f)
                curveToRelative(12f, 12f, 18.7f, 28.3f, 18.7f, 45.3f)
                lineTo(384f, 448f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(64f, 512f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineToRelative(0f, -96f)
                lineToRelative(60.3f, 0f)
                lineToRelative(48.8f, 62.7f)
                curveToRelative(5.1f, 6.6f, 13.3f, 10f, 21.6f, 9.1f)
                reflectiveCurveToRelative(15.5f, -6.1f, 19.1f, -13.6f)
                lineToRelative(42.9f, -91.2f)
                lineToRelative(9.9f, 19.8f)
                curveToRelative(4.1f, 8.1f, 12.4f, 13.3f, 21.5f, 13.3f)
                lineToRelative(72f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-57.2f, 0f)
                lineToRelative(-25.4f, -50.7f)
                curveToRelative(-4.1f, -8.2f, -12.6f, -13.4f, -21.8f, -13.3f)
                reflectiveCurveToRelative(-17.5f, 5.5f, -21.4f, 13.8f)
                lineToRelative(-47.3f, 100.6f)
                lineToRelative(-32f, -41.1f)
                curveTo(86.4f, 307.4f, 79.4f, 304f, 72f, 304f)
                lineTo(0f, 304f)
                lineTo(0f, 64f)
                close()
                moveToRelative(208f, -5.5f)
                lineToRelative(0f, 93.5f)
                curveToRelative(0f, 13.3f, 10.7f, 24f, 24f, 24f)
                lineTo(325.5f, 176f)
                lineTo(208f, 58.5f)
                close()
            }
        }.build()
        return _FileMedicalAlt!!
    }

@Suppress("ObjectPropertyName")
private var _FileMedicalAlt: ImageVector? = null
