package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Molecule48: ImageVector
    get() {
        if (_Molecule48 != null) {
            return _Molecule48!!
        }
        _Molecule48 = ImageVector.Builder(
            name = "Molecule48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(32f, 24f)
                arcToRelative(10f, 10f, 0f, true, false, -8.55f, -4.8f)
                lineToRelative(-5.38f, 3.58f)
                arcToRelative(8f, 8f, 0f, true, false, 0.44f, 9.87f)
                lineToRelative(7.68f, 3.84f)
                arcToRelative(6.01f, 6.01f, 0f, true, false, 1.12f, -2.23f)
                lineToRelative(-7.68f, -3.84f)
                arcToRelative(8f, 8f, 0f, false, false, -0.25f, -5.5f)
                lineToRelative(5.64f, -3.76f)
                arcTo(9.97f, 9.97f, 0f, false, false, 32f, 24f)
                close()
            }
        }.build()
        return _Molecule48!!
    }

@Suppress("ObjectPropertyName")
private var _Molecule48: ImageVector? = null
