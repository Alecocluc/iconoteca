package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Multiplier1x48: ImageVector
    get() {
        if (_Multiplier1x48 != null) {
            return _Multiplier1x48!!
        }
        _Multiplier1x48 = ImageVector.Builder(
            name = "Multiplier1x48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20f, 15.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.78f, -0.77f)
                lineToRelative(-0.02f, 0.01f)
                arcToRelative(8.11f, 8.11f, 0f, false, true, -0.27f, 0.42f)
                curveToRelative(-0.2f, 0.29f, -0.5f, 0.7f, -0.9f, 1.17f)
                curveToRelative(-0.8f, 0.94f, -1.93f, 2.06f, -3.3f, 2.88f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 1.54f, 2.58f)
                arcTo(15.4f, 15.4f, 0f, false, false, 17f, 19.67f)
                verticalLineTo(32.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 3f, 0f)
                verticalLineToRelative(-17f)
                close()
                moveToRelative(6.56f, 8.94f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.12f, 2.12f)
                lineTo(26.88f, 29f)
                lineToRelative(-2.44f, 2.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.12f, 2.12f)
                lineTo(29f, 31.12f)
                lineToRelative(2.44f, 2.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 2.12f, -2.12f)
                lineTo(31.12f, 29f)
                lineToRelative(2.44f, -2.44f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.12f, -2.12f)
                lineTo(29f, 26.88f)
                lineToRelative(-2.44f, -2.44f)
                close()
            }
        }.build()
        return _Multiplier1x48!!
    }

@Suppress("ObjectPropertyName")
private var _Multiplier1x48: ImageVector? = null
