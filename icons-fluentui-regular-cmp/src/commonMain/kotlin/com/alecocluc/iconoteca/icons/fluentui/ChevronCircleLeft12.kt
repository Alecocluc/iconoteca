package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronCircleLeft12: ImageVector
    get() {
        if (_ChevronCircleLeft12 != null) {
            return _ChevronCircleLeft12!!
        }
        _ChevronCircleLeft12 = ImageVector.Builder(
            name = "ChevronCircleLeft12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.15f, 7.85f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.7f)
                lineTo(5.71f, 6f)
                lineToRelative(1.14f, -1.15f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.7f)
                lineToRelative(-1.5f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 0.7f)
                lineToRelative(1.5f, 1.5f)
                close()
                moveTo(6f, 11f)
                arcTo(5f, 5f, 0f, true, false, 6f, 1f)
                arcToRelative(5f, 5f, 0f, false, false, 0f, 10f)
                close()
                moveToRelative(4f, -5f)
                arcToRelative(4f, 4f, 0f, true, true, -8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
            }
        }.build()
        return _ChevronCircleLeft12!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronCircleLeft12: ImageVector? = null
