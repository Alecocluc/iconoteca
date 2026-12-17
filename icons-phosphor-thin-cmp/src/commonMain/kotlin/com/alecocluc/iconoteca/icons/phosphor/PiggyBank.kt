package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.PiggyBank: ImageVector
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
            ) {
                moveTo(188f, 116f)
                arcToRelative(8f, 8f, 0f, true, true, -8f, -8f)
                arcTo(8f, 8f, 0f, false, true, 188f, 116f)
                close()
                moveTo(152f, 68f)
                horizontalLineTo(112f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, 8f)
                horizontalLineToRelative(40f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(92f, 44f)
                verticalLineToRelative(32f)
                arcToRelative(20f, 20f, 0f, false, true, -20f, 20f)
                horizontalLineToRelative(-5.18f)
                lineToRelative(-17.16f, 48f)
                arcToRelative(12f, 12f, 0f, false, true, -11.3f, 8f)
                horizontalLineTo(177.64f)
                arcToRelative(12f, 12f, 0f, false, true, -11.3f, -8f)
                lineToRelative(-2.87f, -8f)
                horizontalLineTo(100.53f)
                lineToRelative(-2.87f, 8f)
                arcToRelative(12f, 12f, 0f, false, true, -11.3f, 8f)
                horizontalLineTo(73.64f)
                arcToRelative(12f, 12f, 0f, false, true, -11.3f, -8f)
                lineToRelative(-12.82f, -35.9f)
                arcToRelative(83.73f, 83.73f, 0f, false, true, -21.4f, -51.76f)
                arcTo(20f, 20f, 0f, false, false, 12f, 144f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                arcToRelative(28f, 28f, 0f, false, true, 24.09f, -27.72f)
                arcTo(84.1f, 84.1f, 0f, false, true, 112f, 36f)
                horizontalLineTo(216f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                horizontalLineTo(179.8f)
                arcToRelative(84f, 84f, 0f, false, true, 41.31f, 42.63f)
                curveToRelative(0.76f, 1.76f, 1.47f, 3.55f, 2.11f, 5.37f)
                horizontalLineTo(224f)
                arcTo(20f, 20f, 0f, false, true, 244f, 112f)
                close()
                moveToRelative(-8f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, -12f, -12f)
                horizontalLineToRelative(-3.66f)
                arcToRelative(4f, 4f, 0f, false, true, -3.82f, -2.8f)
                arcToRelative(74.45f, 74.45f, 0f, false, false, -2.75f, -7.39f)
                arcTo(76f, 76f, 0f, false, false, 144f, 44f)
                horizontalLineTo(112f)
                arcTo(76f, 76f, 0f, false, false, 56f, 171.34f)
                arcToRelative(4f, 4f, 0f, false, true, 0.82f, 1.36f)
                lineToRelative(13.09f, 36.65f)
                arcTo(4f, 4f, 0f, false, false, 73.64f, 212f)
                horizontalLineTo(86.36f)
                arcToRelative(4f, 4f, 0f, false, false, 3.77f, -2.65f)
                lineTo(94f, 198.65f)
                arcTo(4f, 4f, 0f, false, true, 97.71f, 196f)
                horizontalLineToRelative(68.58f)
                arcToRelative(4f, 4f, 0f, false, true, 3.76f, 2.65f)
                lineToRelative(3.82f, 10.7f)
                arcToRelative(4f, 4f, 0f, false, false, 3.77f, 2.65f)
                horizontalLineToRelative(12.72f)
                arcToRelative(4f, 4f, 0f, false, false, 3.77f, -2.65f)
                lineToRelative(18.1f, -50.7f)
                arcTo(4f, 4f, 0f, false, true, 216f, 156f)
                horizontalLineToRelative(8f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                close()
            }
        }.build()
        return _PiggyBank!!
    }

@Suppress("ObjectPropertyName")
private var _PiggyBank: ImageVector? = null
