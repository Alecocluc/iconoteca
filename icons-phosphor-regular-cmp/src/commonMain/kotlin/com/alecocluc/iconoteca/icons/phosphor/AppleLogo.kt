package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Regular.AppleLogo: ImageVector
    get() {
        if (_AppleLogo != null) {
            return _AppleLogo!!
        }
        _AppleLogo = ImageVector.Builder(
            name = "AppleLogo",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(223.3f, 169.59f)
                arcToRelative(8.07f, 8.07f, 0f, false, false, -2.8f, -3.4f)
                curveTo(203.53f, 154.53f, 200f, 134.64f, 200f, 120f)
                curveToRelative(0f, -17.67f, 13.47f, -33.06f, 21.5f, -40.67f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -11.62f)
                curveTo(208.82f, 55.74f, 187.82f, 48f, 168f, 48f)
                arcToRelative(72.2f, 72.2f, 0f, false, false, -40f, 12.13f)
                arcToRelative(71.56f, 71.56f, 0f, false, false, -90.71f, 9.09f)
                arcTo(74.63f, 74.63f, 0f, false, false, 16f, 123.4f)
                arcToRelative(127.06f, 127.06f, 0f, false, false, 40.14f, 89.73f)
                arcTo(39.8f, 39.8f, 0f, false, false, 83.59f, 224f)
                horizontalLineToRelative(87.68f)
                arcToRelative(39.84f, 39.84f, 0f, false, false, 29.12f, -12.57f)
                arcToRelative(125f, 125f, 0f, false, false, 17.82f, -24.6f)
                curveTo(225.23f, 174f, 224.33f, 172f, 223.3f, 169.59f)
                close()
                moveToRelative(-34.63f, 30.94f)
                arcToRelative(23.76f, 23.76f, 0f, false, true, -17.4f, 7.47f)
                horizontalLineTo(83.59f)
                arcToRelative(23.82f, 23.82f, 0f, false, true, -16.44f, -6.51f)
                arcTo(111.14f, 111.14f, 0f, false, true, 32f, 123f)
                arcTo(58.5f, 58.5f, 0f, false, true, 48.65f, 80.47f)
                arcTo(54.81f, 54.81f, 0f, false, true, 88f, 64f)
                horizontalLineToRelative(0.78f)
                arcTo(55.45f, 55.45f, 0f, false, true, 123f, 76.28f)
                arcToRelative(8f, 8f, 0f, false, false, 10f, 0f)
                arcTo(55.44f, 55.44f, 0f, false, true, 168f, 64f)
                arcToRelative(70.64f, 70.64f, 0f, false, true, 36f, 10.35f)
                curveToRelative(-13f, 14.52f, -20f, 30.47f, -20f, 45.65f)
                curveToRelative(0f, 23.77f, 7.64f, 42.73f, 22.18f, 55.3f)
                arcTo(105.82f, 105.82f, 0f, false, true, 188.67f, 200.53f)
                close()
                moveTo(128.23f, 30f)
                arcTo(40f, 40f, 0f, false, true, 167f, 0f)
                horizontalLineToRelative(1f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineToRelative(-1f)
                arcToRelative(24f, 24f, 0f, false, false, -23.24f, 18f)
                arcToRelative(8f, 8f, 0f, true, true, -15.5f, -4f)
                close()
            }
        }.build()
        return _AppleLogo!!
    }

@Suppress("ObjectPropertyName")
private var _AppleLogo: ImageVector? = null
