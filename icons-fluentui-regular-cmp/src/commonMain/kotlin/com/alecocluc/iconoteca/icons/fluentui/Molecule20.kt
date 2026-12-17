package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Molecule20: ImageVector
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
                moveTo(13f, 10f)
                arcToRelative(4f, 4f, 0f, true, false, -3.77f, -2.67f)
                lineTo(7.1f, 8.39f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 1.3f, 5.08f)
                lineToRelative(2.69f, 1.38f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0.44f, -0.9f)
                lineToRelative(-2.7f, -1.38f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -0.82f, -3.51f)
                lineToRelative(1.66f, -0.84f)
                arcTo(4f, 4f, 0f, false, false, 13f, 10f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(3f, 3f, 0f, true, true, 0f, -6f)
                arcToRelative(3f, 3f, 0f, false, true, 0f, 6f)
                close()
                moveToRelative(-7.5f, 5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                close()
                moveToRelative(9.5f, 1.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
            }
        }.build()
        return _Molecule20!!
    }

@Suppress("ObjectPropertyName")
private var _Molecule20: ImageVector? = null
