package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Dust28: ImageVector
    get() {
        if (_Dust28 != null) {
            return _Dust28!!
        }
        _Dust28 = ImageVector.Builder(
            name = "Dust28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.5f, 3f)
                arcToRelative(6.5f, 6.5f, 0f, false, false, -6.26f, 4.74f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, 0f, 12.52f)
                arcTo(6.5f, 6.5f, 0f, true, false, 21.2f, 14f)
                arcTo(6.5f, 6.5f, 0f, false, false, 16.5f, 3f)
                close()
                moveToRelative(-4.96f, 5.83f)
                arcToRelative(5f, 5f, 0f, true, true, 8.07f, 4.58f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.18f)
                arcToRelative(4.99f, 4.99f, 0f, true, true, -8.07f, 4.58f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.04f, -0.59f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, -9.17f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.04f, -0.58f)
                close()
                moveTo(9f, 4f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 2f, 0f)
                close()
                moveToRelative(16f, 11f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveTo(8f, 25f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
            }
        }.build()
        return _Dust28!!
    }

@Suppress("ObjectPropertyName")
private var _Dust28: ImageVector? = null
