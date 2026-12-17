package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Rounded.ContactEmergency: ImageVector
    get() {
        if (_ContactEmergency != null) {
            return _ContactEmergency!!
        }
        _ContactEmergency = ImageVector.Builder(
            name = "ContactEmergency",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 3f)
                horizontalLineTo(2f)
                curveTo(0.9f, 3f, 0f, 3.9f, 0f, 5f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(20f)
                curveToRelative(1.1f, 0f, 1.99f, -0.9f, 1.99f, -2f)
                lineTo(24f, 5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                close()
                moveTo(9f, 8f)
                curveToRelative(1.65f, 0f, 3f, 1.35f, 3f, 3f)
                reflectiveCurveToRelative(-1.35f, 3f, -3f, 3f)
                reflectiveCurveToRelative(-3f, -1.35f, -3f, -3f)
                reflectiveCurveToRelative(1.35f, -3f, 3f, -3f)
                close()
                moveTo(2.08f, 19f)
                curveToRelative(1.38f, -2.39f, 3.96f, -4f, 6.92f, -4f)
                reflectiveCurveToRelative(5.54f, 1.61f, 6.92f, 4f)
                horizontalLineTo(2.08f)
                close()
                moveToRelative(18.52f, -8.5f)
                curveToRelative(-0.21f, 0.36f, -0.67f, 0.48f, -1.02f, 0.27f)
                lineToRelative(-0.82f, -0.48f)
                verticalLineToRelative(0.95f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                reflectiveCurveToRelative(-0.75f, -0.34f, -0.75f, -0.75f)
                verticalLineToRelative(-0.94f)
                lineToRelative(-0.82f, 0.48f)
                arcToRelative(0.746f, 0.746f, 0f, false, true, -0.75f, -1.29f)
                lineTo(16.5f, 9f)
                lineToRelative(-0.82f, -0.48f)
                arcToRelative(0.742f, 0.742f, 0f, false, true, -0.27f, -1.02f)
                curveToRelative(0.21f, -0.36f, 0.67f, -0.48f, 1.02f, -0.27f)
                lineToRelative(0.82f, 0.48f)
                verticalLineToRelative(-0.96f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                reflectiveCurveToRelative(0.75f, 0.34f, 0.75f, 0.75f)
                verticalLineToRelative(0.95f)
                lineToRelative(0.82f, -0.48f)
                arcToRelative(0.746f, 0.746f, 0f, false, true, 0.75f, 1.29f)
                lineTo(19.5f, 9f)
                lineToRelative(0.82f, 0.48f)
                curveToRelative(0.36f, 0.2f, 0.49f, 0.66f, 0.28f, 1.02f)
                close()
            }
        }.build()
        return _ContactEmergency!!
    }

@Suppress("ObjectPropertyName")
private var _ContactEmergency: ImageVector? = null
