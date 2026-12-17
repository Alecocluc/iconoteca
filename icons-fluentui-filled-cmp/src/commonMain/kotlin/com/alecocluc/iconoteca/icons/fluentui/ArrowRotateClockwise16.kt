package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowRotateClockwise16: ImageVector
    get() {
        if (_ArrowRotateClockwise16 != null) {
            return _ArrowRotateClockwise16!!
        }
        _ArrowRotateClockwise16 = ImageVector.Builder(
            name = "ArrowRotateClockwise16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 3.25f)
                arcTo(4.75f, 4.75f, 0f, false, false, 3.25f, 8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                arcToRelative(6.25f, 6.25f, 0f, true, true, 10.59f, 4.5f)
                horizontalLineToRelative(0.91f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineToRelative(-2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                verticalLineToRelative(0.46f)
                arcTo(4.75f, 4.75f, 0f, false, false, 8f, 3.25f)
                close()
                moveTo(5.75f, 8f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, 4.5f, 0f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -4.5f, 0f)
                close()
                moveTo(8f, 7.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
            }
        }.build()
        return _ArrowRotateClockwise16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowRotateClockwise16: ImageVector? = null
