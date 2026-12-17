package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.StripeLogo: ImageVector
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
                moveTo(166f, 152f)
                curveToRelative(0f, 16.54f, -17.05f, 30f, -38f, 30f)
                reflectiveCurveToRelative(-38f, -13.46f, -38f, -30f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                curveToRelative(0f, 9.76f, 11.91f, 18f, 26f, 18f)
                reflectiveCurveToRelative(26f, -8.24f, 26f, -18f)
                curveToRelative(0f, -11.21f, -10.7f, -15.1f, -28.33f, -20.18f)
                curveToRelative(-15.89f, -4.58f, -33.89f, -9.77f, -33.89f, -27.82f)
                curveToRelative(0f, -17.1f, 15.57f, -30f, 36.22f, -30f)
                curveToRelative(15f, 0f, 27.74f, 6.88f, 33.34f, 18f)
                arcToRelative(6f, 6f, 0f, false, true, -10.71f, 5.42f)
                curveTo(147.08f, 90.36f, 138.41f, 86f, 128f, 86f)
                curveToRelative(-13.81f, 0f, -24.22f, 7.74f, -24.22f, 18f)
                curveToRelative(0f, 8.41f, 9.52f, 11.76f, 25.21f, 16.29f)
                curveTo(145.48f, 125f, 166f, 131f, 166f, 152f)
                close()
                moveTo(222f, 48f)
                verticalLineTo(208f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineTo(48f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, -14f)
                verticalLineTo(48f)
                arcTo(14f, 14f, 0f, false, true, 48f, 34f)
                horizontalLineTo(208f)
                arcTo(14f, 14f, 0f, false, true, 222f, 48f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineTo(208f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineTo(208f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                close()
            }
        }.build()
        return _StripeLogo!!
    }

@Suppress("ObjectPropertyName")
private var _StripeLogo: ImageVector? = null
