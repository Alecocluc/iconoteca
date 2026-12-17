package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Ribbon16: ImageVector
    get() {
        if (_Ribbon16 != null) {
            return _Ribbon16!!
        }
        _Ribbon16 = ImageVector.Builder(
            name = "Ribbon16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1f)
                arcToRelative(5f, 5f, 0f, true, false, 0f, 10f)
                arcTo(5f, 5f, 0f, false, false, 8f, 1f)
                close()
                moveTo(5f, 14.5f)
                verticalLineToRelative(-3.3f)
                arcToRelative(5.97f, 5.97f, 0f, false, false, 6f, 0f)
                verticalLineToRelative(3.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.76f, 0.43f)
                lineTo(8f, 13.58f)
                lineToRelative(-2.24f, 1.35f)
                arcTo(0.5f, 0.5f, 0f, false, true, 5f, 14.5f)
                close()
            }
        }.build()
        return _Ribbon16!!
    }

@Suppress("ObjectPropertyName")
private var _Ribbon16: ImageVector? = null
