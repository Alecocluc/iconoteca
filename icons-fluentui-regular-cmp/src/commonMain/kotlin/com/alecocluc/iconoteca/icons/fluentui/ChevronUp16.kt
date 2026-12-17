package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronUp16: ImageVector
    get() {
        if (_ChevronUp16 != null) {
            return _ChevronUp16!!
        }
        _ChevronUp16 = ImageVector.Builder(
            name = "ChevronUp16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.15f, 10.35f)
                curveToRelative(0.2f, 0.2f, 0.5f, 0.2f, 0.7f, 0f)
                lineTo(8f, 6.21f)
                lineToRelative(4.15f, 4.14f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-4.5f, -4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-4.5f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                close()
            }
        }.build()
        return _ChevronUp16!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronUp16: ImageVector? = null
