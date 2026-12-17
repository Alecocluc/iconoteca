package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.FaceMask: ImageVector
    get() {
        if (_FaceMask != null) {
            return _FaceMask!!
        }
        _FaceMask = ImageVector.Builder(
            name = "FaceMask",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(172f, 104f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, -8f)
                horizontalLineToRelative(80f)
                arcTo(4f, 4f, 0f, false, true, 172f, 104f)
                close()
                moveToRelative(-4f, 28f)
                horizontalLineTo(88f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(80f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(84f, -28f)
                verticalLineToRelative(24f)
                arcToRelative(28f, 28f, 0f, false, true, -28f, 28f)
                horizontalLineToRelative(-7.8f)
                curveToRelative(-5.84f, 14.64f, -18.33f, 27.51f, -37f, 37.86f)
                curveToRelative(-20.53f, 11.41f, -42.54f, 16.57f, -48.8f, 17.89f)
                arcToRelative(11.93f, 11.93f, 0f, false, true, -4.86f, 0f)
                curveToRelative(-6.26f, -1.32f, -28.27f, -6.48f, -48.8f, -17.89f)
                curveToRelative(-18.64f, -10.35f, -31.13f, -23.22f, -37f, -37.86f)
                horizontalLineTo(32f)
                arcTo(28f, 28f, 0f, false, true, 4f, 128f)
                verticalLineTo(104f)
                arcTo(28f, 28f, 0f, false, true, 32f, 76f)
                horizontalLineToRelative(4.06f)
                arcTo(12f, 12f, 0f, false, true, 43.9f, 65.81f)
                lineToRelative(80f, -29.09f)
                arcToRelative(12f, 12f, 0f, false, true, 8.2f, 0f)
                lineToRelative(80f, 29.09f)
                arcTo(12f, 12f, 0f, false, true, 219.94f, 76f)
                horizontalLineTo(224f)
                arcTo(28f, 28f, 0f, false, true, 252f, 104f)
                close()
                moveTo(37.32f, 148f)
                arcTo(53.6f, 53.6f, 0f, false, true, 36f, 136.15f)
                verticalLineTo(84f)
                horizontalLineTo(32f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, 20f)
                verticalLineToRelative(24f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, 20f)
                close()
                moveToRelative(172.16f, 3.27f)
                arcToRelative(4.07f, 4.07f, 0f, false, true, 0.34f, -1f)
                arcTo(46f, 46f, 0f, false, false, 212f, 136.15f)
                verticalLineTo(77.09f)
                arcToRelative(4f, 4f, 0f, false, false, -2.63f, -3.76f)
                lineToRelative(-80f, -29.09f)
                arcToRelative(4f, 4f, 0f, false, false, -2.74f, 0f)
                lineToRelative(-80f, 29.09f)
                arcTo(4f, 4f, 0f, false, false, 44f, 77.09f)
                verticalLineToRelative(59.06f)
                arcToRelative(45.85f, 45.85f, 0f, false, false, 2.18f, 14.11f)
                arcToRelative(4.29f, 4.29f, 0f, false, true, 0.34f, 1f)
                curveToRelative(4.74f, 13.68f, 16.16f, 25.61f, 34.14f, 35.6f)
                curveToRelative(19.55f, 10.86f, 40.57f, 15.79f, 46.55f, 17f)
                arcToRelative(3.82f, 3.82f, 0f, false, false, 1.58f, 0f)
                curveToRelative(6f, -1.26f, 27f, -6.19f, 46.55f, -17f)
                curveTo(193.33f, 176.88f, 204.75f, 165f, 209.48f, 151.27f)
                close()
                moveTo(244f, 104f)
                arcToRelative(20f, 20f, 0f, false, false, -20f, -20f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(52.15f)
                arcTo(53.6f, 53.6f, 0f, false, true, 218.68f, 148f)
                horizontalLineTo(224f)
                arcToRelative(20f, 20f, 0f, false, false, 20f, -20f)
                close()
            }
        }.build()
        return _FaceMask!!
    }

@Suppress("ObjectPropertyName")
private var _FaceMask: ImageVector? = null
