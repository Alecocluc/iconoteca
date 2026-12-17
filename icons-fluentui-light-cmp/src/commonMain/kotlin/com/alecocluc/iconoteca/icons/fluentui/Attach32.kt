package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Attach32: ImageVector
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
                moveTo(17.08f, 4.22f)
                lineTo(2.15f, 19.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, 0.7f)
                lineTo(17.78f, 4.92f)
                arcToRelative(6.57f, 6.57f, 0f, true, true, 9.3f, 9.3f)
                lineTo(13.28f, 28f)
                arcToRelative(3.39f, 3.39f, 0f, true, true, -4.79f, -4.8f)
                lineToRelative(11.86f, -11.86f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, -0.7f)
                lineTo(7.79f, 22.5f)
                arcToRelative(4.39f, 4.39f, 0f, false, false, 6.2f, 6.2f)
                lineToRelative(13.8f, -13.79f)
                arcToRelative(7.57f, 7.57f, 0f, true, false, -10.71f, -10.7f)
                close()
            }
        }.build()
        return _Attach32!!
    }

@Suppress("ObjectPropertyName")
private var _Attach32: ImageVector? = null
