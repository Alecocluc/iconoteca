package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Ribbon20: ImageVector
    get() {
        if (_Ribbon20 != null) {
            return _Ribbon20!!
        }
        _Ribbon20 = ImageVector.Builder(
            name = "Ribbon20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 8f)
                arcTo(6f, 6f, 0f, true, true, 4f, 8f)
                arcToRelative(6f, 6f, 0f, false, true, 12f, 0f)
                close()
                moveToRelative(-6f, 7f)
                curveToRelative(1.49f, 0f, 2.87f, -0.46f, 4f, -1.25f)
                verticalLineToRelative(3.75f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.8f, 0.4f)
                lineTo(10f, 16f)
                lineToRelative(-3.2f, 1.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.8f, -0.4f)
                verticalLineToRelative(-3.75f)
                arcTo(6.97f, 6.97f, 0f, false, false, 10f, 15f)
                close()
            }
        }.build()
        return _Ribbon20!!
    }

@Suppress("ObjectPropertyName")
private var _Ribbon20: ImageVector? = null
