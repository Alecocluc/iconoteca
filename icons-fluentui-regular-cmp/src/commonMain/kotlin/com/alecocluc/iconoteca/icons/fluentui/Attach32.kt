package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Attach32: ImageVector
    get() {
        if (_Attach32 != null) {
            return _Attach32!!
        }
        _Attach32 = ImageVector.Builder(
            name = "Attach32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.22f, 4.36f)
                arcToRelative(8.07f, 8.07f, 0f, true, true, 11.42f, 11.42f)
                lineToRelative(-12.8f, 12.79f)
                arcToRelative(4.89f, 4.89f, 0f, false, true, -6.9f, -6.92f)
                lineTo(19.28f, 10.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 1.42f)
                lineTo(9.35f, 23.07f)
                arcToRelative(2.89f, 2.89f, 0f, false, false, 4.08f, 4.08f)
                lineToRelative(12.8f, -12.79f)
                arcToRelative(6.07f, 6.07f, 0f, true, false, -8.6f, -8.58f)
                lineTo(3.72f, 19.7f)
                arcToRelative(1f, 1f, 0f, true, true, -1.42f, -1.42f)
                lineTo(16.22f, 4.36f)
                close()
            }
        }.build()
        return _Attach32!!
    }

@Suppress("ObjectPropertyName")
private var _Attach32: ImageVector? = null
