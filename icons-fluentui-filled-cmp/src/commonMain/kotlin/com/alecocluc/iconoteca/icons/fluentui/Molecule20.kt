package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Molecule20: ImageVector
    get() {
        if (_Molecule20 != null) {
            return _Molecule20!!
        }
        _Molecule20 = ImageVector.Builder(
            name = "Molecule20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 6f)
                arcToRelative(4f, 4f, 0f, false, true, -7.33f, 2.22f)
                lineToRelative(-1.66f, 0.84f)
                arcToRelative(3.49f, 3.49f, 0f, false, true, 0.82f, 3.5f)
                lineToRelative(2.7f, 1.4f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -0.44f, 0.89f)
                lineToRelative(-2.7f, -1.38f)
                arcTo(3.5f, 3.5f, 0f, true, true, 7.1f, 8.39f)
                lineToRelative(2.13f, -1.06f)
                arcTo(4f, 4f, 0f, true, true, 17f, 6f)
                close()
            }
        }.build()
        return _Molecule20!!
    }

@Suppress("ObjectPropertyName")
private var _Molecule20: ImageVector? = null
