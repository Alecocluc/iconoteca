package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Checkmark32: ImageVector
    get() {
        if (_Checkmark32 != null) {
            return _Checkmark32!!
        }
        _Checkmark32 = ImageVector.Builder(
            name = "Checkmark32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(29.73f, 5.31f)
                arcToRelative(1f, 1f, 0f, false, true, -0.04f, 1.42f)
                lineToRelative(-19f, 18f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, -0.05f)
                lineToRelative(-7f, -7.5f)
                arcToRelative(1f, 1f, 0f, true, true, 1.46f, -1.36f)
                lineToRelative(6.31f, 6.76f)
                lineToRelative(18.27f, -17.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.42f, 0.03f)
                close()
            }
        }.build()
        return _Checkmark32!!
    }

@Suppress("ObjectPropertyName")
private var _Checkmark32: ImageVector? = null
