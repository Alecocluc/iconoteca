package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronCircleUp12: ImageVector
    get() {
        if (_ChevronCircleUp12 != null) {
            return _ChevronCircleUp12!!
        }
        _ChevronCircleUp12 = ImageVector.Builder(
            name = "ChevronCircleUp12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.15f, 6.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineTo(6f, 5.71f)
                lineToRelative(1.15f, 1.14f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineToRelative(-1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-1.5f, 1.5f)
                close()
                moveTo(1f, 6f)
                arcToRelative(5f, 5f, 0f, true, false, 10f, 0f)
                arcTo(5f, 5f, 0f, false, false, 1f, 6f)
                close()
                moveToRelative(5f, 4f)
                arcToRelative(4f, 4f, 0f, true, true, 0f, -8f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                close()
            }
        }.build()
        return _ChevronCircleUp12!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronCircleUp12: ImageVector? = null
