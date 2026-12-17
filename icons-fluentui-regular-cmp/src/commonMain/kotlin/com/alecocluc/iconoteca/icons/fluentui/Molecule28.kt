package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Molecule28: ImageVector
    get() {
        if (_Molecule28 != null) {
            return _Molecule28!!
        }
        _Molecule28 = ImageVector.Builder(
            name = "Molecule28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19f, 14f)
                arcToRelative(6f, 6f, 0f, true, false, -5.36f, -3.3f)
                lineToRelative(-3.36f, 2.35f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, -0.3f, 5.3f)
                lineToRelative(5.2f, 3.04f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0.77f, -1.29f)
                lineToRelative(-5.23f, -3.05f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0.16f, -2.59f)
                lineToRelative(3.6f, -2.52f)
                arcTo(5.99f, 5.99f, 0f, false, false, 19f, 14f)
                close()
                moveToRelative(0f, -1.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, 9f)
                close()
                moveToRelative(-12.5f, 6f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, -6f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, 6f)
                close()
                moveToRelative(14f, 4f)
                arcToRelative(2f, 2f, 0f, true, true, -4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, 4f, 0f)
                close()
            }
        }.build()
        return _Molecule28!!
    }

@Suppress("ObjectPropertyName")
private var _Molecule28: ImageVector? = null
