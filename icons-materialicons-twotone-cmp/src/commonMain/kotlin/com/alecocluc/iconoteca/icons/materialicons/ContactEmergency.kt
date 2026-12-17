package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.ContactEmergency: ImageVector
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
                fillAlpha = 0.3f,
            ) {
                moveTo(2f, 19f)
                horizontalLineToRelative(0.08f)
                curveToRelative(1.38f, -2.39f, 3.96f, -4f, 6.92f, -4f)
                reflectiveCurveToRelative(5.54f, 1.61f, 6.92f, 4f)
                horizontalLineTo(22f)
                verticalLineTo(5f)
                horizontalLineTo(2f)
                verticalLineToRelative(14f)
                close()
                moveTo(15.03f, 8.15f)
                lineToRelative(0.75f, -1.3f)
                lineToRelative(1.47f, 0.85f)
                verticalLineTo(6f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(1.7f)
                lineToRelative(1.47f, -0.85f)
                lineToRelative(0.75f, 1.3f)
                lineTo(19.5f, 9f)
                lineToRelative(1.47f, 0.85f)
                lineToRelative(-0.75f, 1.3f)
                lineToRelative(-1.47f, -0.85f)
                verticalLineTo(12f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(-1.7f)
                lineToRelative(-1.47f, 0.85f)
                lineToRelative(-0.75f, -1.3f)
                lineTo(16.5f, 9f)
                lineToRelative(-1.47f, -0.85f)
                close()
                moveTo(9f, 8f)
                curveToRelative(1.65f, 0f, 3f, 1.35f, 3f, 3f)
                reflectiveCurveToRelative(-1.35f, 3f, -3f, 3f)
                reflectiveCurveToRelative(-3f, -1.35f, -3f, -3f)
                reflectiveCurveToRelative(1.35f, -3f, 3f, -3f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 14f)
                curveToRelative(1.65f, 0f, 3f, -1.35f, 3f, -3f)
                reflectiveCurveToRelative(-1.35f, -3f, -3f, -3f)
                reflectiveCurveToRelative(-3f, 1.35f, -3f, 3f)
                reflectiveCurveToRelative(1.35f, 3f, 3f, 3f)
                close()
                moveToRelative(0f, -4f)
                curveToRelative(0.54f, 0f, 1f, 0.46f, 1f, 1f)
                reflectiveCurveToRelative(-0.46f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.46f, -1f, -1f)
                reflectiveCurveToRelative(0.46f, -1f, 1f, -1f)
                close()
            }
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
                moveTo(4.54f, 19f)
                curveToRelative(1.1f, -1.22f, 2.69f, -2f, 4.46f, -2f)
                reflectiveCurveToRelative(3.36f, 0.78f, 4.46f, 2f)
                horizontalLineTo(4.54f)
                close()
                moveTo(22f, 19f)
                horizontalLineToRelative(-6.08f)
                curveToRelative(-1.38f, -2.39f, -3.96f, -4f, -6.92f, -4f)
                reflectiveCurveToRelative(-5.54f, 1.61f, -6.92f, 4f)
                horizontalLineTo(2f)
                verticalLineTo(5f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(14f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(15.78f, 11.15f)
                lineToRelative(1.47f, -0.85f)
                verticalLineTo(12f)
                horizontalLineToRelative(1.5f)
                verticalLineToRelative(-1.7f)
                lineToRelative(1.47f, 0.85f)
                lineToRelative(0.75f, -1.3f)
                lineTo(19.5f, 9f)
                lineToRelative(1.47f, -0.85f)
                lineToRelative(-0.75f, -1.3f)
                lineToRelative(-1.47f, 0.85f)
                verticalLineTo(6f)
                horizontalLineToRelative(-1.5f)
                verticalLineToRelative(1.7f)
                lineToRelative(-1.47f, -0.85f)
                lineToRelative(-0.75f, 1.3f)
                lineTo(16.5f, 9f)
                lineToRelative(-1.47f, 0.85f)
                close()
            }
        }.build()
        return _ContactEmergency!!
    }

@Suppress("ObjectPropertyName")
private var _ContactEmergency: ImageVector? = null
