package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Flashlight: ImageVector
    get() {
        if (_Flashlight != null) {
            return _Flashlight!!
        }
        _Flashlight = ImageVector.Builder(
            name = "Flashlight",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(184f, 18f)
                horizontalLineTo(72f)
                arcTo(14f, 14f, 0f, false, false, 58f, 32f)
                verticalLineTo(77.33f)
                arcToRelative(14f, 14f, 0f, false, false, 2.8f, 8.4f)
                lineToRelative(20.8f, 27.73f)
                arcToRelative(2f, 2f, 0f, false, true, 0.4f, 1.21f)
                verticalLineTo(224f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, 14f)
                horizontalLineToRelative(64f)
                arcToRelative(14f, 14f, 0f, false, false, 14f, -14f)
                verticalLineTo(114.67f)
                arcToRelative(2f, 2f, 0f, false, true, 0.4f, -1.2f)
                lineToRelative(20.8f, -27.74f)
                arcToRelative(14f, 14f, 0f, false, false, 2.8f, -8.4f)
                verticalLineTo(32f)
                arcTo(14f, 14f, 0f, false, false, 184f, 18f)
                close()
                moveTo(72f, 30f)
                horizontalLineTo(184f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineTo(58f)
                horizontalLineTo(70f)
                verticalLineTo(32f)
                arcTo(2f, 2f, 0f, false, true, 72f, 30f)
                close()
                moveTo(185.6f, 78.53f)
                lineToRelative(-20.8f, 27.74f)
                arcToRelative(14f, 14f, 0f, false, false, -2.8f, 8.4f)
                verticalLineTo(224f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineTo(96f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(114.67f)
                arcToRelative(14f, 14f, 0f, false, false, -2.8f, -8.4f)
                lineTo(70.4f, 78.54f)
                arcToRelative(2f, 2f, 0f, false, true, -0.4f, -1.21f)
                verticalLineTo(70f)
                horizontalLineTo(186f)
                verticalLineToRelative(7.33f)
                arcTo(2f, 2f, 0f, false, true, 185.6f, 78.53f)
                close()
                moveTo(134f, 120f)
                verticalLineToRelative(32f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(120f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
            }
        }.build()
        return _Flashlight!!
    }

@Suppress("ObjectPropertyName")
private var _Flashlight: ImageVector? = null
