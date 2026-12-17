package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Sharp.PersonPinCircle: ImageVector
    get() {
        if (_PersonPinCircle != null) {
            return _PersonPinCircle!!
        }
        _PersonPinCircle = ImageVector.Builder(
            name = "PersonPinCircle",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 11f)
                curveToRelative(-1.33f, 0f, -4f, 0.67f, -4f, 2f)
                verticalLineToRelative(0.16f)
                curveToRelative(0.97f, 1.12f, 2.4f, 1.84f, 4f, 1.84f)
                reflectiveCurveToRelative(3.03f, -0.72f, 4f, -1.84f)
                verticalLineTo(13f)
                curveToRelative(0f, -1.33f, -2.67f, -2f, -4f, -2f)
                close()
                moveToRelative(0f, -1f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                reflectiveCurveToRelative(-2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                close()
                moveToRelative(0f, -8f)
                curveToRelative(4.2f, 0f, 8f, 3.22f, 8f, 8.2f)
                curveToRelative(0f, 3.32f, -2.67f, 7.25f, -8f, 11.8f)
                curveToRelative(-5.33f, -4.55f, -8f, -8.48f, -8f, -11.8f)
                curveTo(4f, 5.22f, 7.8f, 2f, 12f, 2f)
                close()
            }
        }.build()
        return _PersonPinCircle!!
    }

@Suppress("ObjectPropertyName")
private var _PersonPinCircle: ImageVector? = null
