package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CircleMultipleConcentric24: ImageVector
    get() {
        if (_CircleMultipleConcentric24 != null) {
            return _CircleMultipleConcentric24!!
        }
        _CircleMultipleConcentric24 = ImageVector.Builder(
            name = "CircleMultipleConcentric24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 12f)
                arcToRelative(8f, 8f, 0f, true, true, 16f, 0f)
                arcToRelative(8f, 8f, 0f, false, true, -16f, 0f)
                close()
                moveToRelative(8f, -10f)
                arcToRelative(10f, 10f, 0f, true, false, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, -20f)
                close()
                moveTo(8f, 12f)
                arcToRelative(4f, 4f, 0f, true, true, 8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, -8f, 0f)
                close()
                moveToRelative(4f, -6f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, 12f)
                arcToRelative(6f, 6f, 0f, false, false, 0f, -12f)
                close()
            }
        }.build()
        return _CircleMultipleConcentric24!!
    }

@Suppress("ObjectPropertyName")
private var _CircleMultipleConcentric24: ImageVector? = null
