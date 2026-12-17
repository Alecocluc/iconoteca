package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Prohibited20: ImageVector
    get() {
        if (_Prohibited20 != null) {
            return _Prohibited20!!
        }
        _Prohibited20 = ImageVector.Builder(
            name = "Prohibited20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 10f)
                arcToRelative(8f, 8f, 0f, true, true, -16f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, 16f, 0f)
                close()
                moveToRelative(-1.5f, 0f)
                curveToRelative(0f, -1.52f, -0.53f, -2.93f, -1.4f, -4.04f)
                lineTo(5.96f, 15.1f)
                arcTo(6.5f, 6.5f, 0f, false, false, 16.5f, 10f)
                close()
                moveTo(4.9f, 14.04f)
                lineToRelative(9.14f, -9.14f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -9.13f, 9.13f)
                close()
            }
        }.build()
        return _Prohibited20!!
    }

@Suppress("ObjectPropertyName")
private var _Prohibited20: ImageVector? = null
