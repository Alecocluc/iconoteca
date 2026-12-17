package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.FStop16: ImageVector
    get() {
        if (_FStop16 != null) {
            return _FStop16!!
        }
        _FStop16 = ImageVector.Builder(
            name = "FStop16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.06f, 4.1f)
                curveToRelative(0.19f, -1.17f, 1.4f, -1.89f, 2.53f, -1.49f)
                lineToRelative(0.4f, 0.15f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0.51f, -1.42f)
                lineToRelative(-0.4f, -0.14f)
                curveToRelative(-2.01f, -0.72f, -4.18f, 0.56f, -4.53f, 2.66f)
                lineTo(7.1f, 6.75f)
                horizontalLineTo(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                horizontalLineToRelative(2.35f)
                lineToRelative(-0.43f, 2.63f)
                arcToRelative(1.92f, 1.92f, 0f, false, true, -2.93f, 1.3f)
                lineToRelative(-0.34f, -0.21f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -0.8f, 1.26f)
                lineToRelative(0.34f, 0.22f)
                arcToRelative(3.42f, 3.42f, 0f, false, false, 5.2f, -2.32f)
                lineToRelative(0.48f, -2.88f)
                horizontalLineToRelative(2.13f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(8.62f)
                lineToRelative(0.44f, -2.65f)
                close()
            }
        }.build()
        return _FStop16!!
    }

@Suppress("ObjectPropertyName")
private var _FStop16: ImageVector? = null
