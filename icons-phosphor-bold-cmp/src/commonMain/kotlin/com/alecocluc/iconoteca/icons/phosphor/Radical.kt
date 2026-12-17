package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Bold.Radical: ImageVector
    get() {
        if (_Radical != null) {
            return _Radical!!
        }
        _Radical = ImageVector.Builder(
            name = "Radical",
            defaultWidth = 256.dp,
            defaultHeight = 256.dp,
            viewportWidth = 256f,
            viewportHeight = 256f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(244f, 72f)
                verticalLineTo(96f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                verticalLineTo(84f)
                horizontalLineTo(128.32f)
                lineTo(83.24f, 204.21f)
                arcToRelative(12f, 12f, 0f, false, true, -22.47f, 0f)
                lineToRelative(-48f, -128f)
                arcToRelative(12f, 12f, 0f, true, true, 22.47f, -8.43f)
                lineToRelative(36.76f, 98f)
                lineToRelative(36.77f, -98f)
                arcTo(12f, 12f, 0f, false, true, 120f, 60f)
                horizontalLineTo(232f)
                arcTo(12f, 12f, 0f, false, true, 244f, 72f)
                close()
            }
        }.build()
        return _Radical!!
    }

@Suppress("ObjectPropertyName")
private var _Radical: ImageVector? = null
