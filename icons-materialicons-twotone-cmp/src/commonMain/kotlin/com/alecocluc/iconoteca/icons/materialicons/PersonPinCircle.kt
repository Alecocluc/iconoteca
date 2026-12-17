package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.PersonPinCircle: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(18.5f, 10.2f)
                curveToRelative(0f, 2.57f, -2.1f, 5.79f, -6.16f, 9.51f)
                lineToRelative(-0.34f, 0.3f)
                lineToRelative(-0.34f, -0.31f)
                curveTo(7.6f, 15.99f, 5.5f, 12.77f, 5.5f, 10.2f)
                curveToRelative(0f, -3.84f, 2.82f, -6.7f, 6.5f, -6.7f)
                reflectiveCurveToRelative(6.5f, 2.85f, 6.5f, 6.7f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 11f)
                curveToRelative(1.33f, 0f, 4f, 0.67f, 4f, 2f)
                verticalLineToRelative(0.16f)
                curveToRelative(-0.97f, 1.12f, -2.4f, 1.84f, -4f, 1.84f)
                reflectiveCurveToRelative(-3.03f, -0.72f, -4f, -1.84f)
                verticalLineTo(13f)
                curveToRelative(0f, -1.33f, 2.67f, -2f, 4f, -2f)
                close()
                moveToRelative(0f, -1f)
                curveToRelative(-1.1f, 0f, -2f, -0.9f, -2f, -2f)
                reflectiveCurveToRelative(0.9f, -2f, 2f, -2f)
                reflectiveCurveToRelative(2f, 0.9f, 2f, 2f)
                reflectiveCurveToRelative(-0.9f, 2f, -2f, 2f)
                close()
                moveToRelative(6f, 0.2f)
                curveTo(18f, 6.57f, 15.35f, 4f, 12f, 4f)
                reflectiveCurveToRelative(-6f, 2.57f, -6f, 6.2f)
                curveToRelative(0f, 2.34f, 1.95f, 5.44f, 6f, 9.14f)
                curveToRelative(4.05f, -3.7f, 6f, -6.8f, 6f, -9.14f)
                close()
                moveTo(12f, 2f)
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
