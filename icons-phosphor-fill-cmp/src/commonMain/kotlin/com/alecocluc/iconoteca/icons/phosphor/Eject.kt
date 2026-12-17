package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Eject: ImageVector
    get() {
        if (_Eject != null) {
            return _Eject!!
        }
        _Eject = ImageVector.Builder(
            name = "Eject",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(224f, 176f)
                verticalLineToRelative(24f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, 16f)
                horizontalLineTo(48f)
                arcToRelative(16f, 16f, 0f, false, true, -16f, -16f)
                verticalLineTo(176f)
                arcToRelative(16f, 16f, 0f, false, true, 16f, -16f)
                horizontalLineTo(208f)
                arcTo(16f, 16f, 0f, false, true, 224f, 176f)
                close()
                moveTo(48.24f, 144f)
                horizontalLineTo(207.76f)
                arcToRelative(16.18f, 16.18f, 0f, false, false, 14.93f, -9.76f)
                arcToRelative(15.59f, 15.59f, 0f, false, false, -3.1f, -17.12f)
                lineTo(145.86f, 39.61f)
                arcToRelative(24.76f, 24.76f, 0f, false, false, -35.72f, 0f)
                lineTo(36.41f, 117.12f)
                horizontalLineToRelative(0f)
                arcToRelative(15.59f, 15.59f, 0f, false, false, -3.1f, 17.12f)
                arcTo(16.18f, 16.18f, 0f, false, false, 48.24f, 144f)
                close()
            }
        }.build()
        return _Eject!!
    }

@Suppress("ObjectPropertyName")
private var _Eject: ImageVector? = null
