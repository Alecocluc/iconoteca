package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.ContactPage: ImageVector
    get() {
        if (_ContactPage != null) {
            return _ContactPage!!
        }
        _ContactPage = ImageVector.Builder(
            name = "ContactPage",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(13.17f, 4f)
                lineTo(18f, 8.83f)
                verticalLineTo(20f)
                horizontalLineTo(6f)
                verticalLineTo(4f)
                horizontalLineToRelative(7.17f)
                moveTo(12f, 14f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                reflectiveCurveToRelative(-2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                close()
                moveToRelative(4f, 3.43f)
                curveToRelative(0f, -0.81f, -0.48f, -1.53f, -1.22f, -1.85f)
                arcToRelative(6.95f, 6.95f, 0f, false, false, -5.56f, 0f)
                arcTo(2.01f, 2.01f, 0f, false, false, 8f, 17.43f)
                verticalLineTo(18f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-0.57f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.17f, 4f)
                lineTo(18f, 8.83f)
                verticalLineTo(20f)
                horizontalLineTo(6f)
                verticalLineTo(4f)
                horizontalLineToRelative(7.17f)
                moveTo(14f, 2f)
                horizontalLineTo(6f)
                curveToRelative(-1.1f, 0f, -2f, 0.9f, -2f, 2f)
                verticalLineToRelative(16f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(12f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                verticalLineTo(8f)
                lineToRelative(-6f, -6f)
                close()
                moveToRelative(-2f, 12f)
                curveToRelative(1.1f, 0f, 2f, -0.9f, 2f, -2f)
                reflectiveCurveToRelative(-0.9f, -2f, -2f, -2f)
                reflectiveCurveToRelative(-2f, 0.9f, -2f, 2f)
                reflectiveCurveToRelative(0.9f, 2f, 2f, 2f)
                close()
                moveToRelative(4f, 3.43f)
                curveToRelative(0f, -0.81f, -0.48f, -1.53f, -1.22f, -1.85f)
                arcToRelative(6.95f, 6.95f, 0f, false, false, -5.56f, 0f)
                arcTo(2.01f, 2.01f, 0f, false, false, 8f, 17.43f)
                verticalLineTo(18f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(-0.57f)
                close()
            }
        }.build()
        return _ContactPage!!
    }

@Suppress("ObjectPropertyName")
private var _ContactPage: ImageVector? = null
