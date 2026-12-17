package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.LocalFireDepartment: ImageVector
    get() {
        if (_LocalFireDepartment != null) {
            return _LocalFireDepartment!!
        }
        _LocalFireDepartment = ImageVector.Builder(
            name = "LocalFireDepartment",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(16.2f, 8.65f)
                curveToRelative(-0.64f, 0.42f, -1.4f, 0.65f, -2.18f, 0.65f)
                curveToRelative(-2.06f, 0f, -3.77f, -1.55f, -3.99f, -3.55f)
                curveTo(8.13f, 7.35f, 6f, 9.84f, 6f, 13f)
                curveToRelative(0f, 1.79f, 0.79f, 3.4f, 2.04f, 4.5f)
                curveToRelative(-0.04f, -0.34f, -0.23f, -1.88f, 1.13f, -3.22f)
                lineTo(12f, 11.5f)
                lineToRelative(2.83f, 2.78f)
                curveToRelative(1.35f, 1.33f, 1.17f, 2.86f, 1.13f, 3.21f)
                verticalLineToRelative(0.01f)
                arcTo(5.982f, 5.982f, 0f, false, false, 18f, 13f)
                curveToRelative(0f, -1.65f, -0.66f, -3.22f, -1.8f, -4.35f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveToRelative(12f, 14.31f)
                lineToRelative(-1.42f, 1.4f)
                curveToRelative(-0.38f, 0.36f, -0.58f, 0.84f, -0.58f, 1.35f)
                curveToRelative(0f, 1.07f, 0.9f, 1.94f, 2f, 1.94f)
                reflectiveCurveToRelative(2f, -0.87f, 2f, -1.94f)
                curveToRelative(0f, -0.51f, -0.2f, -0.99f, -0.57f, -1.36f)
                lineTo(12f, 14.31f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveToRelative(16f, 6f)
                lineToRelative(-0.44f, 0.55f)
                curveToRelative(-0.42f, 0.52f, -0.98f, 0.75f, -1.54f, 0.75f)
                curveTo(13f, 7.3f, 12f, 6.52f, 12f, 5.3f)
                verticalLineTo(2f)
                reflectiveCurveTo(4f, 6f, 4f, 13f)
                curveToRelative(0f, 4.42f, 3.58f, 8f, 8f, 8f)
                reflectiveCurveToRelative(8f, -3.58f, 8f, -8f)
                curveToRelative(0f, -2.96f, -1.61f, -5.62f, -4f, -7f)
                close()
                moveToRelative(-4f, 13f)
                curveToRelative(-1.1f, 0f, -2f, -0.87f, -2f, -1.94f)
                curveToRelative(0f, -0.51f, 0.2f, -0.99f, 0.58f, -1.36f)
                lineTo(12f, 14.3f)
                lineToRelative(1.43f, 1.4f)
                curveToRelative(0.37f, 0.37f, 0.57f, 0.85f, 0.57f, 1.36f)
                curveToRelative(0f, 1.07f, -0.9f, 1.94f, -2f, 1.94f)
                close()
                moveToRelative(3.96f, -1.5f)
                curveToRelative(0.04f, -0.36f, 0.22f, -1.89f, -1.13f, -3.22f)
                lineTo(12f, 11.5f)
                lineToRelative(-2.83f, 2.78f)
                curveTo(7.81f, 15.62f, 8f, 17.16f, 8.04f, 17.5f)
                arcTo(5.982f, 5.982f, 0f, false, true, 6f, 13f)
                curveToRelative(0f, -3.16f, 2.13f, -5.65f, 4.03f, -7.25f)
                arcToRelative(4.024f, 4.024f, 0f, false, false, 3.99f, 3.55f)
                curveToRelative(0.78f, 0f, 1.54f, -0.23f, 2.18f, -0.66f)
                arcTo(6.175f, 6.175f, 0f, false, true, 18f, 13f)
                curveToRelative(0f, 1.79f, -0.79f, 3.4f, -2.04f, 4.5f)
                close()
            }
        }.build()
        return _LocalFireDepartment!!
    }

@Suppress("ObjectPropertyName")
private var _LocalFireDepartment: ImageVector? = null
