package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Molecule32: ImageVector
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
                arcToRelative(7f, 7f, 0f, true, false, -6.18f, -3.71f)
                lineToRelative(-2.76f, 2.14f)
                arcToRelative(5.5f, 5.5f, 0f, true, false, -0.17f, 6.38f)
                lineToRelative(4.59f, 2.67f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0.55f, -0.84f)
                lineToRelative(-4.6f, -2.68f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, 0.12f, -4.64f)
                lineToRelative(2.8f, -2.18f)
                arcTo(6.99f, 6.99f, 0f, false, false, 22f, 16f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(6f, 6f, 0f, true, true, 0f, -12f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, 12f)
                close()
                moveTo(8.5f, 22f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, 9f)
                close()
                moveTo(25f, 25.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 7f, 0f)
                close()
            }
        }.build()
        return _Molecule32!!
    }

@Suppress("ObjectPropertyName")
private var _Molecule32: ImageVector? = null
