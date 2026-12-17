package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Duotone.PiggyBank: ImageVector
    get() {
        if (_PiggyBank != null) {
            return _PiggyBank!!
        }
        _PiggyBank = ImageVector.Builder(
            name = "PiggyBank",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
                fillAlpha = 0.2f,
            ) {
                moveTo(240f, 112f)
                verticalLineToRelative(32f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineToRelative(-8f)
                lineToRelative(-18.1f, 50.69f)
                arcToRelative(8f, 8f, 0f, false, true, -7.54f, 5.31f)
                horizontalLineTo(177.64f)
                arcToRelative(8f, 8f, 0f, false, true, -7.54f, -5.31f)
                lineTo(166.29f, 200f)
                horizontalLineTo(97.71f)
                lineTo(93.9f, 210.69f)
                arcTo(8f, 8f, 0f, false, true, 86.36f, 216f)
                horizontalLineTo(73.64f)
                arcToRelative(8f, 8f, 0f, false, true, -7.54f, -5.31f)
                lineTo(53f, 174f)
                arcToRelative(79.7f, 79.7f, 0f, false, true, -21f, -54f)
                horizontalLineToRelative(0f)
                arcToRelative(80f, 80f, 0f, false, true, 80f, -80f)
                horizontalLineToRelative(32f)
                arcToRelative(80f, 80f, 0f, false, true, 73.44f, 48.22f)
                arcToRelative(82.22f, 82.22f, 0f, false, true, 2.9f, 7.78f)
                horizontalLineTo(224f)
                arcTo(16f, 16f, 0f, false, true, 240f, 112f)
                close()
            }
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(192f, 116f)
                arcToRelative(12f, 12f, 0f, true, true, -12f, -12f)
                arcTo(12f, 12f, 0f, false, true, 192f, 116f)
                close()
                moveTo(152f, 64f)
                horizontalLineTo(112f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                horizontalLineToRelative(40f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, -16f)
                close()
                moveToRelative(96f, 48f)
                verticalLineToRelative(32f)
                arcToRelative(24f, 24f, 0f, false, true, -24f, 24f)
                horizontalLineToRelative(-2.36f)
                lineToRelative(-16.21f, 45.38f)
                arcTo(16f, 16f, 0f, false, true, 190.36f, 224f)
                horizontalLineTo(177.64f)
                arcToRelative(16f, 16f, 0f, false, true, -15.07f, -10.62f)
                lineTo(160.65f, 208f)
                horizontalLineToRelative(-57.3f)
                lineToRelative(-1.92f, 5.38f)
                arcTo(16f, 16f, 0f, false, true, 86.36f, 224f)
                horizontalLineTo(73.64f)
                arcToRelative(16f, 16f, 0f, false, true, -15.07f, -10.62f)
                lineTo(46f, 178.22f)
                arcToRelative(87.69f, 87.69f, 0f, false, true, -21.44f, -48.38f)
                arcTo(16f, 16f, 0f, false, false, 16f, 144f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                arcToRelative(32f, 32f, 0f, false, true, 24.28f, -31f)
                arcTo(88.12f, 88.12f, 0f, false, true, 112f, 32f)
                horizontalLineTo(216f)
                arcToRelative(8f, 8f, 0f, false, true, 0f, 16f)
                horizontalLineTo(194.61f)
                arcToRelative(87.93f, 87.93f, 0f, false, true, 30.17f, 37f)
                curveToRelative(0.43f, 1f, 0.85f, 2f, 1.25f, 3f)
                arcTo(24f, 24f, 0f, false, true, 248f, 112f)
                close()
                moveToRelative(-16f, 0f)
                arcToRelative(8f, 8f, 0f, false, false, -8f, -8f)
                horizontalLineToRelative(-3.66f)
                arcToRelative(8f, 8f, 0f, false, true, -7.64f, -5.6f)
                arcTo(71.9f, 71.9f, 0f, false, false, 144f, 48f)
                horizontalLineTo(112f)
                arcTo(72f, 72f, 0f, false, false, 58.91f, 168.64f)
                arcToRelative(8f, 8f, 0f, false, true, 1.64f, 2.71f)
                lineTo(73.64f, 208f)
                horizontalLineTo(86.36f)
                lineToRelative(3.82f, -10.69f)
                arcTo(8f, 8f, 0f, false, true, 97.71f, 192f)
                horizontalLineToRelative(68.58f)
                arcToRelative(8f, 8f, 0f, false, true, 7.53f, 5.31f)
                lineTo(177.64f, 208f)
                horizontalLineToRelative(12.72f)
                lineToRelative(18.11f, -50.69f)
                arcTo(8f, 8f, 0f, false, true, 216f, 152f)
                horizontalLineToRelative(8f)
                arcToRelative(8f, 8f, 0f, false, false, 8f, -8f)
                close()
            }
        }.build()
        return _PiggyBank!!
    }

@Suppress("ObjectPropertyName")
private var _PiggyBank: ImageVector? = null
