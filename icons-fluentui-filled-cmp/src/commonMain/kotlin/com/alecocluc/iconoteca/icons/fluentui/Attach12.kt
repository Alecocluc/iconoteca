package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Attach12: ImageVector
    get() {
        if (_Attach12 != null) {
            return _Attach12!!
        }
        _Attach12 = ImageVector.Builder(
            name = "Attach12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.98f, 2.8f)
                arcToRelative(1.7f, 1.7f, 0f, false, false, -2.3f, 0.09f)
                lineToRelative(-3.4f, 3.39f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(3.4f, -3.4f)
                arcToRelative(3.2f, 3.2f, 0f, true, true, 4.45f, 4.58f)
                lineToRelative(-4.72f, 4.5f)
                arcToRelative(1.92f, 1.92f, 0f, false, true, -2.69f, -2.76f)
                lineTo(6.9f, 3.9f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineTo(3.72f, 9.2f)
                arcToRelative(0.42f, 0.42f, 0f, false, false, 0.6f, 0.6f)
                lineToRelative(4.72f, -4.49f)
                arcToRelative(1.7f, 1.7f, 0f, false, false, -0.06f, -2.5f)
                close()
            }
        }.build()
        return _Attach12!!
    }

@Suppress("ObjectPropertyName")
private var _Attach12: ImageVector? = null
