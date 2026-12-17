package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.StripeLogo: ImageVector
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
            ) {
                moveTo(164f, 152f)
                curveToRelative(0f, 15.44f, -16.15f, 28f, -36f, 28f)
                reflectiveCurveToRelative(-36f, -12.56f, -36f, -28f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                curveToRelative(0f, 11f, 12.56f, 20f, 28f, 20f)
                reflectiveCurveToRelative(28f, -9f, 28f, -20f)
                curveToRelative(0f, -12.58f, -11.79f, -16.92f, -29.78f, -22.11f)
                curveTo(111f, 125.51f, 93.78f, 120.54f, 93.78f, 104f)
                curveToRelative(0f, -16f, 14.71f, -28f, 34.22f, -28f)
                curveToRelative(14.2f, 0f, 26.3f, 6.46f, 31.55f, 16.85f)
                arcToRelative(4f, 4f, 0f, true, true, -7.13f, 3.61f)
                curveTo(148.53f, 88.78f, 139.17f, 84f, 128f, 84f)
                curveToRelative(-15f, 0f, -26.22f, 8.6f, -26.22f, 20f)
                curveToRelative(0f, 9.81f, 10.07f, 13.43f, 26.66f, 18.21f)
                reflectiveCurveTo(164f, 132.46f, 164f, 152f)
                close()
                moveTo(220f, 48f)
                verticalLineTo(208f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, 12f)
                horizontalLineTo(48f)
                arcToRelative(12f, 12f, 0f, false, true, -12f, -12f)
                verticalLineTo(48f)
                arcTo(12f, 12f, 0f, false, true, 48f, 36f)
                horizontalLineTo(208f)
                arcTo(12f, 12f, 0f, false, true, 220f, 48f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                horizontalLineTo(48f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                verticalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, 4f)
                horizontalLineTo(208f)
                arcToRelative(4f, 4f, 0f, false, false, 4f, -4f)
                close()
            }
        }.build()
        return _StripeLogo!!
    }

@Suppress("ObjectPropertyName")
private var _StripeLogo: ImageVector? = null
