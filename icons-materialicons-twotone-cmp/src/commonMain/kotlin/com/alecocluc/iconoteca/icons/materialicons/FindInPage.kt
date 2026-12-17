package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.FindInPage: ImageVector
    get() {
        if (_FindInPage != null) {
            return _FindInPage!!
        }
        _FindInPage = ImageVector.Builder(
            name = "FindInPage",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(6f, 4f)
                verticalLineToRelative(16f)
                horizontalLineToRelative(11.6f)
                lineToRelative(-2.85f, -2.85f)
                curveToRelative(-0.83f, 0.55f, -1.79f, 0.83f, -2.75f, 0.83f)
                arcToRelative(5f, 5f, 0f, false, true, -3.53f, -1.46f)
                arcToRelative(4.98f, 4.98f, 0f, false, true, 0f, -7.05f)
                curveTo(9.45f, 8.49f, 10.72f, 8f, 12f, 8f)
                arcToRelative(4.992f, 4.992f, 0f, false, true, 4.17f, 7.74f)
                lineTo(18f, 17.58f)
                verticalLineTo(9f)
                lineToRelative(-5f, -5f)
                horizontalLineTo(6f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 2f)
                horizontalLineTo(6f)
                curveToRelative(-1.1f, 0f, -1.99f, 0.9f, -1.99f, 2f)
                lineTo(4f, 20f)
                curveToRelative(0f, 1.1f, 0.89f, 2f, 1.99f, 2f)
                horizontalLineTo(18f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(8f)
                lineToRelative(-6f, -6f)
                close()
                moveToRelative(4f, 15.58f)
                lineToRelative(-1.84f, -1.84f)
                arcToRelative(4.992f, 4.992f, 0f, false, false, -0.64f, -6.28f)
                arcTo(4.96f, 4.96f, 0f, false, false, 12f, 8f)
                arcToRelative(5f, 5f, 0f, false, false, -3.53f, 1.46f)
                arcToRelative(4.98f, 4.98f, 0f, false, false, 0f, 7.05f)
                arcToRelative(4.982f, 4.982f, 0f, false, false, 6.28f, 0.63f)
                lineTo(17.6f, 20f)
                horizontalLineTo(6f)
                verticalLineTo(4f)
                horizontalLineToRelative(7f)
                lineToRelative(5f, 5f)
                verticalLineToRelative(8.58f)
                close()
                moveToRelative(-3.01f, -4.59f)
                curveToRelative(0f, 0.8f, -0.31f, 1.55f, -0.88f, 2.11f)
                curveToRelative(-0.56f, 0.56f, -1.31f, 0.88f, -2.11f, 0.88f)
                reflectiveCurveToRelative(-1.55f, -0.31f, -2.11f, -0.88f)
                curveToRelative(-0.56f, -0.56f, -0.88f, -1.31f, -0.88f, -2.11f)
                reflectiveCurveToRelative(0.31f, -1.55f, 0.88f, -2.11f)
                reflectiveCurveTo(11.2f, 10f, 12f, 10f)
                reflectiveCurveToRelative(1.55f, 0.31f, 2.11f, 0.88f)
                curveToRelative(0.57f, 0.56f, 0.88f, 1.31f, 0.88f, 2.11f)
                close()
            }
        }.build()
        return _FindInPage!!
    }

@Suppress("ObjectPropertyName")
private var _FindInPage: ImageVector? = null
