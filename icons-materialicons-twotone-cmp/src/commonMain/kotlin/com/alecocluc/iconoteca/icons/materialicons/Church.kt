package com.alecocluc.iconoteca.icons.materialicons

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val MaterialIcons.Twotone.Church: ImageVector
    get() {
        if (_Church != null) {
            return _Church!!
        }
        _Church = ImageVector.Builder(
            name = "Church",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.3f,
            ) {
                moveTo(16f, 10.04f)
                lineTo(12f, 8f)
                lineToRelative(-4f, 2.04f)
                verticalLineToRelative(3.35f)
                lineTo(4f, 15.2f)
                verticalLineTo(20f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-2.04f)
                curveToRelative(0f, -1.69f, 1.35f, -3.06f, 3f, -3.06f)
                reflectiveCurveToRelative(3f, 1.37f, 3f, 3.06f)
                verticalLineTo(20f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-4.79f)
                lineToRelative(-4f, -1.81f)
                verticalLineToRelative(-3.36f)
                close()
                moveToRelative(-4f, 3.46f)
                curveToRelative(-0.83f, 0f, -1.5f, -0.67f, -1.5f, -1.5f)
                reflectiveCurveToRelative(0.67f, -1.5f, 1.5f, -1.5f)
                reflectiveCurveToRelative(1.5f, 0.67f, 1.5f, 1.5f)
                reflectiveCurveToRelative(-0.67f, 1.5f, -1.5f, 1.5f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 12.22f)
                verticalLineTo(9f)
                lineToRelative(-5f, -2.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(2f)
                verticalLineTo(3f)
                horizontalLineToRelative(-2f)
                verticalLineTo(1f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                horizontalLineTo(9f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(1.5f)
                lineTo(6f, 9f)
                verticalLineToRelative(3.22f)
                lineTo(2f, 14f)
                verticalLineToRelative(8f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.55f, 0.45f, -1f, 1f, -1f)
                reflectiveCurveToRelative(1f, 0.45f, 1f, 1f)
                verticalLineToRelative(4f)
                horizontalLineToRelative(9f)
                verticalLineToRelative(-8f)
                lineToRelative(-4f, -1.78f)
                close()
                moveTo(20f, 20f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(-2.04f)
                curveToRelative(0f, -1.69f, -1.35f, -3.06f, -3f, -3.06f)
                reflectiveCurveToRelative(-3f, 1.37f, -3f, 3.06f)
                verticalLineTo(20f)
                horizontalLineTo(4f)
                verticalLineToRelative(-4.79f)
                lineToRelative(4f, -1.81f)
                verticalLineToRelative(-3.35f)
                lineTo(12f, 8f)
                lineToRelative(4f, 2.04f)
                verticalLineToRelative(3.35f)
                lineToRelative(4f, 1.81f)
                verticalLineTo(20f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 12f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -3f, 0f)
                close()
            }
        }.build()
        return _Church!!
    }

@Suppress("ObjectPropertyName")
private var _Church: ImageVector? = null
