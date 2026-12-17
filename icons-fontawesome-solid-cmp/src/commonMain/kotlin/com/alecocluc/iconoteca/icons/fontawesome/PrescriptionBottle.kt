package com.alecocluc.iconoteca.icons.fontawesome

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FontAwesome.Solid.PrescriptionBottle: ImageVector
    get() {
        if (_PrescriptionBottle != null) {
            return _PrescriptionBottle!!
        }
        _PrescriptionBottle = ImageVector.Builder(
            name = "PrescriptionBottle",
            defaultWidth = 384.dp,
            defaultHeight = 512.dp,
            viewportWidth = 384f,
            viewportHeight = 512f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(0f, 32f)
                curveTo(0f, 14.3f, 14.3f, 0f, 32f, 0f)
                lineTo(352f, 0f)
                curveToRelative(17.7f, 0f, 32f, 14.3f, 32f, 32f)
                lineToRelative(0f, 32f)
                curveToRelative(0f, 17.7f, -14.3f, 32f, -32f, 32f)
                lineTo(32f, 96f)
                curveTo(14.3f, 96f, 0f, 81.7f, 0f, 64f)
                lineTo(0f, 32f)
                close()
                moveTo(32f, 144f)
                lineToRelative(320f, 0f)
                lineToRelative(0f, 304f)
                curveToRelative(0f, 35.3f, -28.7f, 64f, -64f, 64f)
                lineTo(96f, 512f)
                curveToRelative(-35.3f, 0f, -64f, -28.7f, -64f, -64f)
                lineToRelative(72f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-72f, 0f)
                lineToRelative(0f, -48f)
                lineToRelative(72f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-72f, 0f)
                lineToRelative(0f, -48f)
                lineToRelative(72f, 0f)
                curveToRelative(13.3f, 0f, 24f, -10.7f, 24f, -24f)
                reflectiveCurveToRelative(-10.7f, -24f, -24f, -24f)
                lineToRelative(-72f, 0f)
                lineToRelative(0f, -64f)
                close()
            }
        }.build()
        return _PrescriptionBottle!!
    }

@Suppress("ObjectPropertyName")
private var _PrescriptionBottle: ImageVector? = null
