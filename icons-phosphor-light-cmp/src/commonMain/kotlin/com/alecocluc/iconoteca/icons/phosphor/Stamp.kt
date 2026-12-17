package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Stamp: ImageVector
    get() {
        if (_Stamp != null) {
            return _Stamp!!
        }
        _Stamp = ImageVector.Builder(
            name = "Stamp",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(222f, 224f)
                arcToRelative(6f, 6f, 0f, false, true, -6f, 6f)
                horizontalLineTo(40f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                horizontalLineTo(216f)
                arcTo(6f, 6f, 0f, false, true, 222f, 224f)
                close()
                moveToRelative(0f, -80f)
                verticalLineToRelative(40f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, 14f)
                horizontalLineTo(48f)
                arcToRelative(14f, 14f, 0f, false, true, -14f, -14f)
                verticalLineTo(144f)
                arcToRelative(14f, 14f, 0f, false, true, 14f, -14f)
                horizontalLineToRelative(58.9f)
                lineTo(90.68f, 54.29f)
                arcTo(30f, 30f, 0f, false, true, 120f, 18f)
                horizontalLineToRelative(16f)
                arcToRelative(30f, 30f, 0f, false, true, 29.33f, 36.29f)
                lineTo(149.1f, 130f)
                horizontalLineTo(208f)
                arcTo(14f, 14f, 0f, false, true, 222f, 144f)
                close()
                moveTo(119.17f, 130f)
                horizontalLineToRelative(17.66f)
                lineToRelative(16.76f, -78.23f)
                arcTo(18f, 18f, 0f, false, false, 136f, 30f)
                horizontalLineTo(120f)
                arcToRelative(18f, 18f, 0f, false, false, -17.6f, 21.77f)
                close()
                moveTo(210f, 144f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(48f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(40f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, 2f)
                horizontalLineTo(208f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                close()
            }
        }.build()
        return _Stamp!!
    }

@Suppress("ObjectPropertyName")
private var _Stamp: ImageVector? = null
