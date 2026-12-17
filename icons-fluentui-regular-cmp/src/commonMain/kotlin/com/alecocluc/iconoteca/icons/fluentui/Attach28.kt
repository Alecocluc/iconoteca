package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Attach28: ImageVector
    get() {
        if (_Attach28 != null) {
            return _Attach28!!
        }
        _Attach28 = ImageVector.Builder(
            name = "Attach28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22.46f, 5.04f)
                arcToRelative(5.26f, 5.26f, 0f, false, false, -7.44f, 0f)
                lineTo(3.28f, 16.78f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, -1.06f)
                lineTo(13.96f, 3.98f)
                arcToRelative(6.76f, 6.76f, 0f, true, true, 9.55f, 9.56f)
                lineTo(12.2f, 24.85f)
                arcToRelative(3.93f, 3.93f, 0f, false, true, -5.55f, -5.55f)
                lineTo(17.72f, 8.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.06f, 1.06f)
                lineTo(7.7f, 20.36f)
                arcToRelative(2.43f, 2.43f, 0f, false, false, 3.43f, 3.43f)
                lineToRelative(11.32f, -11.3f)
                arcToRelative(5.26f, 5.26f, 0f, false, false, 0f, -7.45f)
                close()
            }
        }.build()
        return _Attach28!!
    }

@Suppress("ObjectPropertyName")
private var _Attach28: ImageVector? = null
