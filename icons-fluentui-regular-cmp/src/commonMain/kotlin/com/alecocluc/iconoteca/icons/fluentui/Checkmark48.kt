package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Checkmark48: ImageVector
    get() {
        if (_Checkmark48 != null) {
            return _Checkmark48!!
        }
        _Checkmark48 = ImageVector.Builder(
            name = "Checkmark48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40.14f, 12.87f)
                curveToRelative(0.48f, 0.5f, 0.48f, 1.28f, -0.01f, 1.77f)
                lineToRelative(-22.25f, 22f)
                curveToRelative(-0.49f, 0.48f, -1.26f, 0.48f, -1.75f, 0f)
                lineToRelative(-9.25f, -9f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 1.74f, -1.79f)
                lineTo(17f, 34f)
                lineToRelative(21.38f, -21.14f)
                curveToRelative(0.5f, -0.48f, 1.28f, -0.48f, 1.77f, 0.01f)
                close()
            }
        }.build()
        return _Checkmark48!!
    }

@Suppress("ObjectPropertyName")
private var _Checkmark48: ImageVector? = null
