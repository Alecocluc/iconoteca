package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.PenNibStraight: ImageVector
    get() {
        if (_PenNibStraight != null) {
            return _PenNibStraight!!
        }
        _PenNibStraight = ImageVector.Builder(
            name = "PenNibStraight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(220.54f, 124.77f)
                arcToRelative(1.91f, 1.91f, 0f, false, false, -0.15f, -0.28f)
                lineTo(190f, 70.42f)
                verticalLineTo(32f)
                arcToRelative(14f, 14f, 0f, false, false, -14f, -14f)
                horizontalLineTo(80f)
                arcTo(14f, 14f, 0f, false, false, 66f, 32f)
                verticalLineTo(70.44f)
                lineToRelative(-30.4f, 54.05f)
                arcToRelative(1.91f, 1.91f, 0f, false, false, -0.15f, 0.28f)
                arcToRelative(14f, 14f, 0f, false, false, 1.27f, 14.5f)
                arcToRelative(0.76f, 0.76f, 0f, false, true, 0.08f, 0.11f)
                lineToRelative(86.44f, 112.28f)
                arcToRelative(6f, 6f, 0f, false, false, 9.51f, 0f)
                lineToRelative(86.43f, -112.28f)
                arcToRelative(0.76f, 0.76f, 0f, false, true, 0.08f, -0.11f)
                arcTo(14f, 14f, 0f, false, false, 220.54f, 124.77f)
                close()
                moveTo(80f, 30f)
                horizontalLineToRelative(96f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineTo(66f)
                horizontalLineTo(78f)
                verticalLineTo(32f)
                arcTo(2f, 2f, 0f, false, true, 80f, 30f)
                close()
                moveToRelative(48f, 116f)
                arcToRelative(14f, 14f, 0f, true, true, 14f, -14f)
                arcTo(14f, 14f, 0f, false, true, 128f, 146f)
                close()
                moveToRelative(81.63f, -13.88f)
                lineTo(134f, 230.38f)
                verticalLineTo(157.29f)
                arcToRelative(26f, 26f, 0f, true, false, -12f, 0f)
                verticalLineToRelative(73.07f)
                lineTo(46.37f, 132.12f)
                arcToRelative(2f, 2f, 0f, false, true, -0.2f, -1.93f)
                lineTo(75.52f, 78f)
                horizontalLineToRelative(105f)
                lineToRelative(29.34f, 52.19f)
                arcTo(2f, 2f, 0f, false, true, 209.63f, 132.12f)
                close()
            }
        }.build()
        return _PenNibStraight!!
    }

@Suppress("ObjectPropertyName")
private var _PenNibStraight: ImageVector? = null
