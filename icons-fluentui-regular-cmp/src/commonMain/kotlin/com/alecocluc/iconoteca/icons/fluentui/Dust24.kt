package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Dust24: ImageVector
    get() {
        if (_Dust24 != null) {
            return _Dust24!!
        }
        _Dust24 = ImageVector.Builder(
            name = "Dust24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 3f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(14f, 10f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveTo(6f, 22f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(7.75f, -19f)
                arcToRelative(5.25f, 5.25f, 0f, false, false, -5.09f, 3.94f)
                arcToRelative(5.25f, 5.25f, 0f, true, false, 0f, 10.12f)
                arcTo(5.25f, 5.25f, 0f, true, false, 17.42f, 12f)
                arcToRelative(5.24f, 5.24f, 0f, false, false, -3.67f, -9f)
                close()
                moveToRelative(-3.74f, 5.02f)
                arcToRelative(3.75f, 3.75f, 0f, true, true, 5.81f, 3.36f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.24f)
                arcToRelative(3.75f, 3.75f, 0f, true, true, -5.81f, 3.36f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.09f, -0.62f)
                arcToRelative(3.75f, 3.75f, 0f, true, true, 0f, -6.71f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.09f, -0.63f)
                close()
            }
        }.build()
        return _Dust24!!
    }

@Suppress("ObjectPropertyName")
private var _Dust24: ImageVector? = null
