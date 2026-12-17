package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Toilet: ImageVector
    get() {
        if (_Toilet != null) {
            return _Toilet!!
        }
        _Toilet = ImageVector.Builder(
            name = "Toilet",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(118f, 64f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineToRelative(16f)
                arcTo(6f, 6f, 0f, false, true, 118f, 64f)
                close()
                moveToRelative(52.14f, 132f)
                lineToRelative(3.72f, 26f)
                arcTo(14f, 14f, 0f, false, true, 160f, 238f)
                horizontalLineTo(96f)
                arcToRelative(14f, 14f, 0f, false, true, -13.86f, -16f)
                lineToRelative(3.72f, -26f)
                arcTo(94.1f, 94.1f, 0f, false, true, 34f, 112f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, -6f)
                horizontalLineTo(58f)
                verticalLineTo(40f)
                arcTo(14f, 14f, 0f, false, true, 72f, 26f)
                horizontalLineTo(184f)
                arcToRelative(14f, 14f, 0f, false, true, 14f, 14f)
                verticalLineToRelative(66f)
                horizontalLineToRelative(18f)
                arcToRelative(6f, 6f, 0f, false, true, 6f, 6f)
                arcTo(94.1f, 94.1f, 0f, false, true, 170.14f, 196f)
                close()
                moveTo(70f, 106f)
                horizontalLineTo(186f)
                verticalLineTo(40f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(72f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                close()
                moveToRelative(88.71f, 94.84f)
                arcToRelative(94f, 94f, 0f, false, true, -61.42f, 0f)
                lineTo(94f, 223.72f)
                arcToRelative(2f, 2f, 0f, false, false, 0.47f, 1.59f)
                arcTo(2f, 2f, 0f, false, false, 96f, 226f)
                horizontalLineToRelative(64f)
                arcToRelative(2f, 2f, 0f, false, false, 1.51f, -0.69f)
                arcToRelative(2f, 2f, 0f, false, false, 0.47f, -1.59f)
                close()
                moveTo(209.78f, 118f)
                horizontalLineTo(46.22f)
                arcToRelative(82f, 82f, 0f, false, false, 163.56f, 0f)
                close()
            }
        }.build()
        return _Toilet!!
    }

@Suppress("ObjectPropertyName")
private var _Toilet: ImageVector? = null
