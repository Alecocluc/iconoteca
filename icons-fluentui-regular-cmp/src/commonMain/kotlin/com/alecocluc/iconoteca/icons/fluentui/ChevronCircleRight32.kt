package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronCircleRight32: ImageVector
    get() {
        if (_ChevronCircleRight32 != null) {
            return _ChevronCircleRight32!!
        }
        _ChevronCircleRight32 = ImageVector.Builder(
            name = "ChevronCircleRight32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.7f, 9.3f)
                arcToRelative(1f, 1f, 0f, true, false, -1.4f, 1.4f)
                lineToRelative(5.29f, 5.3f)
                lineToRelative(-5.3f, 5.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, 1.4f)
                lineToRelative(5.88f, -5.87f)
                lineToRelative(0.02f, -0.03f)
                lineToRelative(0.08f, -0.08f)
                arcToRelative(1f, 1f, 0f, false, false, 0.29f, -0.72f)
                curveToRelative(0f, -0.26f, -0.1f, -0.48f, -0.3f, -0.72f)
                arcToRelative(1.23f, 1.23f, 0f, false, false, -0.1f, -0.1f)
                lineToRelative(-5.87f, -5.89f)
                close()
                moveTo(16f, 2f)
                arcToRelative(14f, 14f, 0f, true, false, 0f, 28f)
                arcToRelative(14f, 14f, 0f, false, false, 0f, -28f)
                close()
                moveTo(4f, 16f)
                arcToRelative(12f, 12f, 0f, true, true, 24f, 0f)
                arcToRelative(12f, 12f, 0f, false, true, -24f, 0f)
                close()
            }
        }.build()
        return _ChevronCircleRight32!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronCircleRight32: ImageVector? = null
