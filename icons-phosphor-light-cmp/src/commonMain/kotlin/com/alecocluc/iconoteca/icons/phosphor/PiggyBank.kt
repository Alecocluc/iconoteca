package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PiggyBank: ImageVector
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
                moveTo(190f, 116f)
                arcToRelative(10f, 10f, 0f, true, true, -10f, -10f)
                arcTo(10f, 10f, 0f, false, true, 190f, 116f)
                close()
                moveTo(152f, 66f)
                horizontalLineTo(112f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, 12f)
                horizontalLineToRelative(40f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
                moveToRelative(94f, 46f)
                verticalLineToRelative(32f)
                arcToRelative(22f, 22f, 0f, false, true, -22f, 22f)
                horizontalLineToRelative(-3.77f)
                lineToRelative(-16.68f, 46.71f)
                arcTo(14f, 14f, 0f, false, true, 190.36f, 222f)
                horizontalLineTo(177.64f)
                arcToRelative(14f, 14f, 0f, false, true, -13.19f, -9.29f)
                lineTo(162.06f, 206f)
                horizontalLineTo(101.94f)
                lineToRelative(-2.39f, 6.71f)
                arcTo(14f, 14f, 0f, false, true, 86.36f, 222f)
                horizontalLineTo(73.64f)
                arcToRelative(14f, 14f, 0f, false, true, -13.19f, -9.29f)
                lineTo(47.76f, 177.18f)
                arcToRelative(85.72f, 85.72f, 0f, false, true, -21.47f, -50.24f)
                arcTo(18f, 18f, 0f, false, false, 14f, 144f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                arcToRelative(30f, 30f, 0f, false, true, 24.19f, -29.43f)
                arcTo(86.1f, 86.1f, 0f, false, true, 112f, 34f)
                horizontalLineTo(216f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                horizontalLineTo(187.82f)
                arcToRelative(85.92f, 85.92f, 0f, false, true, 35.12f, 39.83f)
                curveToRelative(0.6f, 1.38f, 1.16f, 2.77f, 1.68f, 4.18f)
                arcTo(22f, 22f, 0f, false, true, 246f, 112f)
                close()
                moveToRelative(-12f, 0f)
                arcToRelative(10f, 10f, 0f, false, false, -10f, -10f)
                horizontalLineToRelative(-3.66f)
                arcToRelative(6f, 6f, 0f, false, true, -5.73f, -4.2f)
                arcToRelative(71.4f, 71.4f, 0f, false, false, -2.68f, -7.19f)
                arcTo(74f, 74f, 0f, false, false, 144f, 46f)
                horizontalLineTo(112f)
                arcTo(74f, 74f, 0f, false, false, 57.44f, 170f)
                arcToRelative(5.81f, 5.81f, 0f, false, true, 1.22f, 2f)
                lineToRelative(13.09f, 36.64f)
                arcTo(2f, 2f, 0f, false, false, 73.64f, 210f)
                horizontalLineTo(86.36f)
                arcToRelative(2f, 2f, 0f, false, false, 1.89f, -1.33f)
                lineTo(92.06f, 198f)
                arcToRelative(6f, 6f, 0f, false, true, 5.65f, -4f)
                horizontalLineToRelative(68.58f)
                arcToRelative(6f, 6f, 0f, false, true, 5.65f, 4f)
                lineToRelative(3.81f, 10.69f)
                arcToRelative(2f, 2f, 0f, false, false, 1.89f, 1.33f)
                horizontalLineToRelative(12.72f)
                arcToRelative(2f, 2f, 0f, false, false, 1.89f, -1.33f)
                lineTo(210.35f, 158f)
                arcToRelative(6f, 6f, 0f, false, true, 5.65f, -4f)
                horizontalLineToRelative(8f)
                arcToRelative(10f, 10f, 0f, false, false, 10f, -10f)
                close()
            }
        }.build()
        return _PiggyBank!!
    }

@Suppress("ObjectPropertyName")
private var _PiggyBank: ImageVector? = null
