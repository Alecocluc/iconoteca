package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.RunCircle: ImageVector
    get() {
        if (_RunCircle != null) {
            return _RunCircle!!
        }
        _RunCircle = ImageVector.Builder(
            name = "RunCircle",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(12f, 4f)
                curveToRelative(-4.42f, 0f, -8f, 3.58f, -8f, 8f)
                reflectiveCurveToRelative(3.58f, 8f, 8f, 8f)
                reflectiveCurveToRelative(8f, -3.58f, 8f, -8f)
                reflectiveCurveToRelative(-3.58f, -8f, -8f, -8f)
                close()
                moveToRelative(1.5f, 2f)
                curveToRelative(0.55f, 0f, 1f, 0.45f, 1f, 1f)
                reflectiveCurveToRelative(-0.45f, 1f, -1f, 1f)
                reflectiveCurveToRelative(-1f, -0.45f, -1f, -1f)
                reflectiveCurveToRelative(0.45f, -1f, 1f, -1f)
                close()
                moveToRelative(2.5f, 6f)
                curveToRelative(-0.7f, 0f, -2.01f, -0.54f, -2.91f, -1.76f)
                lineToRelative(-0.41f, 2.35f)
                lineTo(14f, 14.03f)
                verticalLineTo(18f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-3.58f)
                lineToRelative(-1.11f, -1.21f)
                lineToRelative(-0.52f, 2.64f)
                lineToRelative(-3.77f, -0.77f)
                lineToRelative(0.2f, -0.98f)
                lineToRelative(2.78f, 0.57f)
                lineToRelative(0.96f, -4.89f)
                lineToRelative(-1.54f, 0.57f)
                verticalLineTo(12f)
                horizontalLineTo(9f)
                verticalLineTo(9.65f)
                lineToRelative(3.28f, -1.21f)
                curveToRelative(0.49f, -0.18f, 1.03f, 0.06f, 1.26f, 0.53f)
                curveToRelative(0.83f, 1.7f, 2.05f, 2.03f, 2.46f, 2.03f)
                verticalLineToRelative(1f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 2f)
                curveTo(6.48f, 2f, 2f, 6.48f, 2f, 12f)
                reflectiveCurveToRelative(4.48f, 10f, 10f, 10f)
                reflectiveCurveToRelative(10f, -4.48f, 10f, -10f)
                reflectiveCurveTo(17.52f, 2f, 12f, 2f)
                close()
                moveToRelative(0f, 18f)
                curveToRelative(-4.42f, 0f, -8f, -3.58f, -8f, -8f)
                reflectiveCurveToRelative(3.58f, -8f, 8f, -8f)
                reflectiveCurveToRelative(8f, 3.58f, 8f, 8f)
                reflectiveCurveToRelative(-3.58f, 8f, -8f, 8f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.54f, 8.97f)
                curveToRelative(-0.23f, -0.47f, -0.76f, -0.71f, -1.26f, -0.53f)
                lineTo(9f, 9.65f)
                verticalLineTo(12f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-1.65f)
                lineToRelative(1.54f, -0.57f)
                lineToRelative(-0.96f, 4.89f)
                lineToRelative(-2.78f, -0.57f)
                lineToRelative(-0.2f, 0.98f)
                lineToRelative(3.76f, 0.77f)
                lineToRelative(0.52f, -2.64f)
                lineTo(13f, 14.42f)
                verticalLineTo(18f)
                horizontalLineToRelative(1f)
                verticalLineToRelative(-3.97f)
                lineToRelative(-1.32f, -1.44f)
                lineToRelative(0.41f, -2.35f)
                curveTo(13.99f, 11.46f, 15.3f, 12f, 16f, 12f)
                verticalLineToRelative(-1f)
                curveToRelative(-0.41f, 0f, -1.63f, -0.33f, -2.46f, -2.03f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.5f, 7f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                close()
            }
        }.build()
        return _RunCircle!!
    }

@Suppress("ObjectPropertyName")
private var _RunCircle: ImageVector? = null
