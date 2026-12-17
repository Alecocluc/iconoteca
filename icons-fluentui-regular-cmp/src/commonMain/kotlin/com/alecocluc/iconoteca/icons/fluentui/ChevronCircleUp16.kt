package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ChevronCircleUp16: ImageVector
    get() {
        if (_ChevronCircleUp16 != null) {
            return _ChevronCircleUp16!!
        }
        _ChevronCircleUp16 = ImageVector.Builder(
            name = "ChevronCircleUp16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1f)
                arcToRelative(7f, 7f, 0f, true, true, 0f, 14f)
                arcTo(7f, 7f, 0f, false, true, 8f, 1f)
                close()
                moveToRelative(0f, 1f)
                arcToRelative(6f, 6f, 0f, true, false, 0f, 12f)
                arcTo(6f, 6f, 0f, false, false, 8f, 2f)
                close()
                moveToRelative(-0.35f, 3.65f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(3f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, 0.7f)
                lineTo(8f, 6.71f)
                lineTo(5.35f, 9.35f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -0.7f, -0.7f)
                lineToRelative(3f, -3f)
                close()
            }
        }.build()
        return _ChevronCircleUp16!!
    }

@Suppress("ObjectPropertyName")
private var _ChevronCircleUp16: ImageVector? = null
