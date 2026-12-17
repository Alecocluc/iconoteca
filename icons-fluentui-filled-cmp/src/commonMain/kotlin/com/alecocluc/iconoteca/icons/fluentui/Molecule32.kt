package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Molecule32: ImageVector
    get() {
        if (_Molecule32 != null) {
            return _Molecule32!!
        }
        _Molecule32 = ImageVector.Builder(
            name = "Molecule32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(22f, 16f)
                arcToRelative(7f, 7f, 0f, true, false, -6.4f, -4.17f)
                lineToRelative(-2.84f, 2.2f)
                arcToRelative(5.49f, 5.49f, 0f, true, false, -0.26f, 7.25f)
                lineToRelative(4.77f, 2.68f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 1.1f, -1.68f)
                lineToRelative(-4.78f, -2.68f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, 0.14f, -3.8f)
                lineToRelative(2.93f, -2.27f)
                arcTo(6.98f, 6.98f, 0f, false, false, 22f, 16f)
                close()
            }
        }.build()
        return _Molecule32!!
    }

@Suppress("ObjectPropertyName")
private var _Molecule32: ImageVector? = null
