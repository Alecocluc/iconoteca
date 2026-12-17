package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Location16: ImageVector
    get() {
        if (_Location16 != null) {
            return _Location16!!
        }
        _Location16 = ImageVector.Builder(
            name = "Location16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.16f, 14.54f)
                curveTo(10.9f, 13.01f, 14f, 9.88f, 14f, 7f)
                arcTo(6f, 6f, 0f, false, false, 2f, 7f)
                curveToRelative(0f, 2.88f, 3.1f, 6.01f, 4.84f, 7.54f)
                curveToRelative(0.67f, 0.6f, 1.65f, 0.6f, 2.32f, 0f)
                close()
                moveTo(6f, 7f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
            }
        }.build()
        return _Location16!!
    }

@Suppress("ObjectPropertyName")
private var _Location16: ImageVector? = null
