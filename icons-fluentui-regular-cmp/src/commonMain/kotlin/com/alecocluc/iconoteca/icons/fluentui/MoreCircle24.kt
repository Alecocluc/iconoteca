package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.MoreCircle24: ImageVector
    get() {
        if (_MoreCircle24 != null) {
            return _MoreCircle24!!
        }
        _MoreCircle24 = ImageVector.Builder(
            name = "MoreCircle24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(20.5f, 12f)
                arcToRelative(8.5f, 8.5f, 0f, true, false, -17f, 0f)
                arcToRelative(8.5f, 8.5f, 0f, false, false, 17f, 0f)
                close()
                moveToRelative(1.5f, 0f)
                arcToRelative(10f, 10f, 0f, true, true, -20f, 0f)
                arcToRelative(10f, 10f, 0f, false, true, 20f, 0f)
                close()
                moveTo(7f, 13.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
                moveToRelative(5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
                moveToRelative(5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
            }
        }.build()
        return _MoreCircle24!!
    }

@Suppress("ObjectPropertyName")
private var _MoreCircle24: ImageVector? = null
