package com.alecocluc.iconoteca.icons.phosphor

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val Phosphor.Fill.Radical: ImageVector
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
                moveTo(208f, 32f)
                horizontalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 32f, 48f)
                verticalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, 16f)
                horizontalLineTo(208f)
                arcToRelative(16f, 16f, 0f, false, false, 16f, -16f)
                verticalLineTo(48f)
                arcTo(16f, 16f, 0f, false, false, 208f, 32f)
                close()
                moveToRelative(0f, 80f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                verticalLineToRelative(-8f)
                horizontalLineTo(125.42f)
                lineToRelative(-30f, 75f)
                arcToRelative(8f, 8f, 0f, false, true, -14.86f, 0f)
                lineToRelative(-32f, -80f)
                arcTo(8f, 8f, 0f, true, true, 63.43f, 93f)
                lineTo(88f, 154.46f)
                lineTo(112.57f, 93f)
                arcTo(8f, 8f, 0f, false, true, 120f, 88f)
                horizontalLineToRelative(80f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                close()
            }
        }.build()
        return _Radical!!
    }

@Suppress("ObjectPropertyName")
private var _Radical: ImageVector? = null
