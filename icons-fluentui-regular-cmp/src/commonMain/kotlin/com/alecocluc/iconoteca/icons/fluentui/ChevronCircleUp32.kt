package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronCircleUp32: ImageVector
    get() {
        if (_ChevronCircleUp32 != null) {
            return _ChevronCircleUp32!!
        }
        _ChevronCircleUp32 = ImageVector.Builder(
            name = "ChevronCircleUp32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 16f)
                arcToRelative(12f, 12f, 0f, true, false, 24f, 0f)
                arcToRelative(12f, 12f, 0f, false, false, -24f, 0f)
                close()
                moveToRelative(12f, 14f)
                arcToRelative(14f, 14f, 0f, true, true, 0f, -28f)
                arcToRelative(14f, 14f, 0f, false, true, 0f, 28f)
                close()
                moveTo(9.3f, 18.7f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.4f)
                lineToRelative(5.87f, -5.89f)
                lineToRelative(0.11f, -0.1f)
                curveToRelative(0.24f, -0.2f, 0.46f, -0.3f, 0.72f, -0.29f)
                arcToRelative(1f, 1f, 0f, false, true, 0.72f, 0.3f)
                lineToRelative(0.1f, 0.1f)
                lineToRelative(5.89f, 5.87f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 1.42f)
                lineTo(16f, 13.4f)
                lineToRelative(-5.3f, 5.3f)
                arcToRelative(1f, 1f, 0f, false, true, -1.4f, 0f)
                close()
            }
        }.build()
        return _ChevronCircleUp32!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronCircleUp32: ImageVector? = null
