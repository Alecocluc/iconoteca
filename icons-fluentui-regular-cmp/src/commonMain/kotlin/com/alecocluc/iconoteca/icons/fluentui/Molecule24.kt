package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Molecule24: ImageVector
    get() {
        if (_Molecule24 != null) {
            return _Molecule24!!
        }
        _Molecule24 = ImageVector.Builder(
            name = "Molecule24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 12f)
                arcToRelative(5f, 5f, 0f, true, false, -4.34f, -2.51f)
                lineToRelative(-2.71f, 1.8f)
                arcTo(3.99f, 3.99f, 0f, false, false, 2f, 14f)
                arcToRelative(4f, 4f, 0f, false, false, 7.18f, 2.43f)
                lineToRelative(3.89f, 1.94f)
                arcToRelative(3f, 3f, 0f, true, false, 0.67f, -1.34f)
                lineToRelative(-3.89f, -1.94f)
                arcToRelative(4f, 4f, 0f, false, false, -0.11f, -2.52f)
                lineToRelative(2.86f, -1.9f)
                curveToRelative(0.9f, 0.82f, 2.09f, 1.33f, 3.4f, 1.33f)
                close()
                moveToRelative(0f, -1.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 0f, -7f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 0f, 7f)
                close()
                moveToRelative(-10f, 6f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 0f, -5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                close()
                moveTo(17.5f, 19f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, -3f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                close()
            }
        }.build()
        return _Molecule24!!
    }

@Suppress("ObjectPropertyName")
private var _Molecule24: ImageVector? = null
