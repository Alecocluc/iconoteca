package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Molecule16: ImageVector
    get() {
        if (_Molecule16 != null) {
            return _Molecule16!!
        }
        _Molecule16 = ImageVector.Builder(
            name = "Molecule16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11f, 8f)
                arcToRelative(3f, 3f, 0f, true, false, -2.7f, -1.7f)
                lineTo(5.94f, 7.45f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, 0.76f, 3.2f)
                lineToRelative(2.3f, 1.15f)
                lineTo(9f, 12f)
                arcToRelative(2f, 2f, 0f, true, false, 0.35f, -1.13f)
                lineTo(7f, 9.69f)
                arcToRelative(2.54f, 2.54f, 0f, false, false, -0.34f, -1.46f)
                lineToRelative(2.23f, -1.11f)
                arcTo(3f, 3f, 0f, false, false, 11f, 8f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, 4f)
                close()
                moveToRelative(-6.5f, 4f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                close()
                moveToRelative(7.5f, 1f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
            }
        }.build()
        return _Molecule16!!
    }

@Suppress("ObjectPropertyName")
private var _Molecule16: ImageVector? = null
