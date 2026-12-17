package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.StripeLogo: ImageVector
    get() {
        if (_StripeLogo != null) {
            return _StripeLogo!!
        }
        _StripeLogo = ImageVector.Builder(
            name = "StripeLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(216f, 48f)
                verticalLineTo(208f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, 8f)
                horizontalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(48f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(208f)
                arcTo(8f, 8f, 0f, false, true, 216f, 48f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(168f, 152f)
                curveToRelative(0f, 17.65f, -17.94f, 32f, -40f, 32f)
                reflectiveCurveToRelative(-40f, -14.35f, -40f, -32f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                curveToRelative(0f, 8.67f, 11f, 16f, 24f, 16f)
                reflectiveCurveToRelative(24f, -7.33f, 24f, -16f)
                curveToRelative(0f, -9.48f, -8.61f, -13f, -26.88f, -18.26f)
                curveTo(109.37f, 129.2f, 89.78f, 123.55f, 89.78f, 104f)
                curveToRelative(0f, -18.24f, 16.43f, -32f, 38.22f, -32f)
                curveToRelative(15.72f, 0f, 29.18f, 7.3f, 35.12f, 19f)
                arcToRelative(8f, 8f, 0f, true, true, -14.27f, 7.22f)
                curveTo(145.64f, 91.94f, 137.65f, 88f, 128f, 88f)
                curveToRelative(-12.67f, 0f, -22.22f, 6.88f, -22.22f, 16f)
                curveToRelative(0f, 7f, 9f, 10.1f, 23.77f, 14.36f)
                curveTo(145.78f, 123f, 168f, 129.45f, 168f, 152f)
                close()
                moveTo(224f, 48f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, true, 48f, 32f)
                horizontalLineTo(208f)
                arcTo(16f, 16f, 0f, false, true, 224f, 48f)
                close()
                moveTo(208f, 208f)
                verticalLineTo(48f)
                horizontalLineTo(48f)
                verticalLineTo(208f)
                horizontalLineTo(208f)
                close()
            }
        }.build()
        return _StripeLogo!!
    }

@Suppress("ObjectPropertyName")
private var _StripeLogo: ImageVector? = null
