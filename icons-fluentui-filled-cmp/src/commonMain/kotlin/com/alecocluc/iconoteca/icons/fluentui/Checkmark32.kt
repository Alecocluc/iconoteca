package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Checkmark32: ImageVector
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
                moveTo(29.9f, 5.14f)
                curveToRelative(0.48f, 0.5f, 0.46f, 1.3f, -0.04f, 1.77f)
                lineToRelative(-19f, 18f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -1.77f, -0.06f)
                lineTo(2.34f, 17.6f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 1.82f, -1.7f)
                lineToRelative(5.9f, 6.33f)
                lineTo(28.14f, 5.09f)
                curveToRelative(0.5f, -0.47f, 1.3f, -0.45f, 1.77f, 0.05f)
                close()
            }
        }.build()
        return _Checkmark32!!
    }

@Suppress("ObjectPropertyName")
private var _Checkmark32: ImageVector? = null
