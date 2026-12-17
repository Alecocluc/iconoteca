package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Power24: ImageVector
    get() {
        if (_Power24 != null) {
            return _Power24!!
        }
        _Power24 = ImageVector.Builder(
            name = "Power24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.2f, 4.84f)
                arcToRelative(1f, 1f, 0f, false, true, 0.85f, 1.82f)
                arcToRelative(7f, 7f, 0f, true, false, 5.92f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, 0.84f, -1.8f)
                arcToRelative(9f, 9f, 0f, true, true, -7.6f, -0.02f)
                close()
                moveTo(12f, 2f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 0.88f)
                verticalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0.12f)
                verticalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
            }
        }.build()
        return _Power24!!
    }

@Suppress("ObjectPropertyName")
private var _Power24: ImageVector? = null
