package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Light.Radical: ImageVector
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
                moveTo(238f, 72f)
                verticalLineTo(96f)
                arcToRelative(6f, 6f, 0f, false, true, -12f, 0f)
                verticalLineTo(78f)
                horizontalLineTo(124.16f)
                lineTo(77.62f, 202.11f)
                arcToRelative(6f, 6f, 0f, false, true, -11.24f, 0f)
                lineToRelative(-48f, -128f)
                arcToRelative(6f, 6f, 0f, false, true, 11.24f, -4.22f)
                lineTo(72f, 182.91f)
                lineToRelative(42.38f, -113f)
                arcTo(6f, 6f, 0f, false, true, 120f, 66f)
                horizontalLineTo(232f)
                arcTo(6f, 6f, 0f, false, true, 238f, 72f)
                close()
            }
        }.build()
        return _Radical!!
    }

@Suppress("ObjectPropertyName")
private var _Radical: ImageVector? = null
