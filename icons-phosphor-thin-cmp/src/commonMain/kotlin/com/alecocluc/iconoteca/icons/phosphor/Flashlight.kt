package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Thin.Flashlight: ImageVector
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
                moveTo(184f, 20f)
                horizontalLineTo(72f)
                arcTo(12f, 12f, 0f, false, false, 60f, 32f)
                verticalLineTo(77.33f)
                arcToRelative(12.05f, 12.05f, 0f, false, false, 2.4f, 7.2f)
                lineToRelative(20.8f, 27.74f)
                arcToRelative(4f, 4f, 0f, false, true, 0.8f, 2.4f)
                verticalLineTo(224f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, 12f)
                horizontalLineToRelative(64f)
                arcToRelative(12f, 12f, 0f, false, false, 12f, -12f)
                verticalLineTo(114.67f)
                arcToRelative(4f, 4f, 0f, false, true, 0.8f, -2.4f)
                lineToRelative(20.8f, -27.74f)
                arcToRelative(12.05f, 12.05f, 0f, false, false, 2.4f, -7.2f)
                verticalLineTo(32f)
                arcTo(12f, 12f, 0f, false, false, 184f, 20f)
                close()
                moveTo(72f, 28f)
                horizontalLineTo(184f)
                arcToRelative(4f, 4f, 0f, false, true, 4f, 4f)
                verticalLineTo(60f)
                horizontalLineTo(68f)
                verticalLineTo(32f)
                arcTo(4f, 4f, 0f, false, true, 72f, 28f)
                close()
                moveTo(187.2f, 79.73f)
                lineToRelative(-20.8f, 27.74f)
                arcToRelative(12.05f, 12.05f, 0f, false, false, -2.4f, 7.2f)
                verticalLineTo(224f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineTo(96f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, -4f)
                verticalLineTo(114.67f)
                arcToRelative(12.05f, 12.05f, 0f, false, false, -2.4f, -7.2f)
                lineTo(68.8f, 79.73f)
                arcToRelative(4f, 4f, 0f, false, true, -0.8f, -2.4f)
                verticalLineTo(68f)
                horizontalLineTo(188f)
                verticalLineToRelative(9.33f)
                arcTo(4f, 4f, 0f, false, true, 187.2f, 79.73f)
                close()
                moveTo(132f, 120f)
                verticalLineToRelative(32f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                verticalLineTo(120f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
            }
        }.build()
        return _Flashlight!!
    }

@Suppress("ObjectPropertyName")
private var _Flashlight: ImageVector? = null
