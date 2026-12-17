package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.IosChevronRight20: ImageVector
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
                moveTo(12.22f, 6.03f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(4.5f, 4.5f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-4.5f, 4.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineTo(16.19f, 10f)
                lineToRelative(-3.97f, -3.97f)
                close()
            }
        }.build()
        return _IosChevronRight20!!
    }

@Suppress("ObjectPropertyName")
private var _IosChevronRight20: ImageVector? = null
