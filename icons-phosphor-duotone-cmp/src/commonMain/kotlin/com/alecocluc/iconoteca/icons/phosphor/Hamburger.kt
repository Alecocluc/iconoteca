package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.Hamburger: ImageVector
    get() {
        if (_Hamburger != null) {
            return _Hamburger!!
        }
        _Hamburger = ImageVector.Builder(
            name = "Hamburger",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(188f, 176f)
                lineToRelative(20f, -7.27f)
                verticalLineTo(184f)
                arcToRelative(32f, 32f, 0f, false, true, -32f, 32f)
                horizontalLineTo(80f)
                arcToRelative(32f, 32f, 0f, false, true, -32f, -32f)
                verticalLineTo(167.27f)
                lineTo(68f, 160f)
                lineToRelative(40f, 16f)
                lineToRelative(40f, -16f)
                close()
                moveToRelative(27.82f, -89.72f)
                curveTo(209.32f, 55.55f, 172.48f, 32f, 128f, 32f)
                reflectiveCurveTo(46.68f, 55.55f, 40.18f, 86.28f)
                arcTo(8f, 8f, 0f, false, false, 48.07f, 96f)
                horizontalLineTo(207.93f)
                arcTo(8f, 8f, 0f, false, false, 215.82f, 86.28f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(48.07f, 104f)
                horizontalLineTo(207.93f)
                arcToRelative(16f, 16f, 0f, false, false, 15.72f, -19.38f)
                curveTo(216.22f, 49.5f, 176f, 24f, 128f, 24f)
                reflectiveCurveTo(39.78f, 49.5f, 32.35f, 84.62f)
                arcTo(16f, 16f, 0f, false, false, 48.07f, 104f)
                close()
                moveTo(128f, 40f)
                curveToRelative(39.82f, 0f, 74.21f, 20.61f, 79.93f, 48f)
                horizontalLineTo(48.07f)
                lineTo(48f, 87.93f)
                curveTo(53.79f, 60.61f, 88.18f, 40f, 128f, 40f)
                close()
                moveTo(229.26f, 152.48f)
                lineToRelative(-41.13f, 15f)
                lineTo(151f, 152.57f)
                arcToRelative(8f, 8f, 0f, false, false, -5.94f, 0f)
                lineToRelative(-37f, 14.81f)
                lineTo(71f, 152.57f)
                arcToRelative(8f, 8f, 0f, false, false, -5.7f, -0.09f)
                lineToRelative(-44f, 16f)
                arcToRelative(8f, 8f, 0f, false, false, 5.47f, 15f)
                lineTo(40f, 178.69f)
                verticalLineTo(184f)
                arcToRelative(40f, 40f, 0f, false, false, 40f, 40f)
                horizontalLineToRelative(96f)
                arcToRelative(40f, 40f, 0f, false, false, 40f, -40f)
                verticalLineToRelative(-9.67f)
                lineToRelative(18.73f, -6.81f)
                arcToRelative(8f, 8f, 0f, true, false, -5.47f, -15f)
                close()
                moveTo(200f, 184f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, 24f)
                horizontalLineTo(80f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, -24f)
                verticalLineTo(172.88f)
                lineToRelative(11.87f, -4.32f)
                lineTo(105f, 183.43f)
                arcToRelative(8f, 8f, 0f, false, false, 5.94f, 0f)
                lineToRelative(37f, -14.81f)
                lineToRelative(37f, 14.81f)
                arcToRelative(8f, 8f, 0f, false, false, 5.7f, 0.09f)
                lineToRelative(9.27f, -3.37f)
                close()
                moveTo(16f, 128f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, -8f)
                horizontalLineTo(232f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(24f)
                arcTo(8f, 8f, 0f, false, true, 16f, 128f)
                close()
            }
        }.build()
        return _Hamburger!!
    }

@Suppress("ObjectPropertyName")
private var _Hamburger: ImageVector? = null
