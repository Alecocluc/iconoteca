package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.ContactPhone: ImageVector
    get() {
        if (_ContactPhone != null) {
            return _ContactPhone!!
        }
        _ContactPhone = ImageVector.Builder(
            name = "ContactPhone",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(22f, 5f)
                horizontalLineTo(2f)
                verticalLineToRelative(14f)
                horizontalLineToRelative(20f)
                verticalLineTo(5f)
                close()
                moveTo(9f, 6f)
                curveToRelative(1.65f, 0f, 3f, 1.35f, 3f, 3f)
                reflectiveCurveToRelative(-1.35f, 3f, -3f, 3f)
                reflectiveCurveToRelative(-3f, -1.35f, -3f, -3f)
                reflectiveCurveToRelative(1.35f, -3f, 3f, -3f)
                close()
                moveToRelative(6f, 12f)
                horizontalLineTo(3f)
                verticalLineToRelative(-1.41f)
                curveTo(3f, 14.08f, 6.97f, 13f, 9f, 13f)
                reflectiveCurveToRelative(6f, 1.08f, 6f, 3.58f)
                verticalLineTo(18f)
                close()
                moveToRelative(2.85f, -4f)
                horizontalLineToRelative(1.64f)
                lineTo(21f, 16f)
                lineToRelative(-1.99f, 1.99f)
                arcTo(7.512f, 7.512f, 0f, false, true, 16.28f, 14f)
                curveToRelative(-0.18f, -0.64f, -0.28f, -1.31f, -0.28f, -2f)
                reflectiveCurveToRelative(0.1f, -1.36f, 0.28f, -2f)
                arcToRelative(7.474f, 7.474f, 0f, false, true, 2.73f, -3.99f)
                lineTo(21f, 8f)
                lineToRelative(-1.51f, 2f)
                horizontalLineToRelative(-1.64f)
                curveToRelative(-0.22f, 0.63f, -0.35f, 1.3f, -0.35f, 2f)
                reflectiveCurveToRelative(0.13f, 1.37f, 0.35f, 2f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 21f)
                horizontalLineToRelative(20f)
                curveToRelative(1.1f, 0f, 1.99f, -0.9f, 1.99f, -2f)
                lineTo(24f, 5f)
                curveToRelative(0f, -1.1f, -0.9f, -2f, -2f, -2f)
                horizontalLineTo(2f)
                curveTo(0.9f, 3f, 0f, 3.9f, 0f, 5f)
                verticalLineToRelative(14f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                close()
                moveTo(2f, 5f)
                horizontalLineToRelative(20f)
                verticalLineToRelative(14f)
                horizontalLineTo(2f)
                verticalLineTo(5f)
                close()
                moveToRelative(17.49f, 5f)
                lineTo(21f, 8f)
                lineToRelative(-1.99f, -1.99f)
                arcTo(7.474f, 7.474f, 0f, false, false, 16.28f, 10f)
                curveToRelative(-0.18f, 0.64f, -0.28f, 1.31f, -0.28f, 2f)
                reflectiveCurveToRelative(0.1f, 1.36f, 0.28f, 2f)
                arcToRelative(7.512f, 7.512f, 0f, false, false, 2.73f, 3.99f)
                lineTo(21f, 16f)
                lineToRelative(-1.51f, -2f)
                horizontalLineToRelative(-1.64f)
                curveToRelative(-0.22f, -0.63f, -0.35f, -1.3f, -0.35f, -2f)
                reflectiveCurveToRelative(0.13f, -1.37f, 0.35f, -2f)
                horizontalLineToRelative(1.64f)
                close()
                moveTo(9f, 12f)
                curveToRelative(1.65f, 0f, 3f, -1.35f, 3f, -3f)
                reflectiveCurveToRelative(-1.35f, -3f, -3f, -3f)
                reflectiveCurveToRelative(-3f, 1.35f, -3f, 3f)
                reflectiveCurveToRelative(1.35f, 3f, 3f, 3f)
                close()
                moveToRelative(0f, -4f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                close()
                moveToRelative(0f, 5f)
                curveToRelative(-2.03f, 0f, -6f, 1.08f, -6f, 3.58f)
                verticalLineTo(18f)
                horizontalLineToRelative(12f)
                verticalLineToRelative(-1.41f)
                curveTo(15f, 14.08f, 11.03f, 13f, 9f, 13f)
                close()
                moveToRelative(-3.52f, 3f)
                curveToRelative(0.74f, -0.5f, 2.22f, -1f, 3.52f, -1f)
                reflectiveCurveToRelative(2.77f, 0.49f, 3.52f, 1f)
                horizontalLineTo(5.48f)
                close()
            }
        }.build()
        return _ContactPhone!!
    }

@Suppress("ObjectPropertyName")
private var _ContactPhone: ImageVector? = null
