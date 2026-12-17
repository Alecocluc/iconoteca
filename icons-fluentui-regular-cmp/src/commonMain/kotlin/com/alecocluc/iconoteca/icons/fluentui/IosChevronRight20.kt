package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.IosChevronRight20: ImageVector
    get() {
        if (_IosChevronRight20 != null) {
            return _IosChevronRight20!!
        }
        _IosChevronRight20 = ImageVector.Builder(
            name = "IosChevronRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.65f, 5.85f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, -0.7f)
                lineToRelative(4.5f, 4.5f)
                curveToRelative(0.2f, 0.2f, 0.2f, 0.5f, 0f, 0.7f)
                lineToRelative(-4.5f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, -0.7f)
                lineTo(16.79f, 10f)
                lineToRelative(-4.14f, -4.15f)
                close()
            }
        }.build()
        return _IosChevronRight20!!
    }

@Suppress("ObjectPropertyName")
private var _IosChevronRight20: ImageVector? = null
