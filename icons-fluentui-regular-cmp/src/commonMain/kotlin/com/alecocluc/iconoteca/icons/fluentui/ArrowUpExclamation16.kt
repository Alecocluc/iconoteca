package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowUpExclamation16: ImageVector
    get() {
        if (_ArrowUpExclamation16 != null) {
            return _ArrowUpExclamation16!!
        }
        _ArrowUpExclamation16 = ImageVector.Builder(
            name = "ArrowUpExclamation16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 14.5f)
                verticalLineTo(2.7f)
                lineToRelative(1.15f, 1.15f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.7f, -0.7f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.7f, 0f)
                lineToRelative(-2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, 0.7f)
                lineTo(11f, 2.71f)
                verticalLineTo(14.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                close()
                moveToRelative(-7.5f, -2f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, 1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                close()
                moveToRelative(-1.75f, 0.75f)
                arcToRelative(1.75f, 1.75f, 0f, true, true, 3.5f, 0f)
                arcToRelative(1.75f, 1.75f, 0f, false, true, -3.5f, 0f)
                close()
                moveTo(3f, 3.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 3f, 0f)
                curveToRelative(0f, 2.16f, -0.63f, 4.5f, -0.99f, 5.64f)
                arcToRelative(0.52f, 0.52f, 0f, false, true, -0.51f, 0.36f)
                arcToRelative(0.52f, 0.52f, 0f, false, true, -0.51f, -0.36f)
                arcTo(20.46f, 20.46f, 0f, false, true, 3f, 3.5f)
                close()
                moveTo(4.5f, 1f)
                arcTo(2.5f, 2.5f, 0f, false, false, 2f, 3.5f)
                curveToRelative(0f, 2.32f, 0.67f, 4.77f, 1.04f, 5.94f)
                curveToRelative(0.2f, 0.65f, 0.8f, 1.06f, 1.46f, 1.06f)
                curveToRelative(0.66f, 0f, 1.26f, -0.41f, 1.46f, -1.06f)
                arcTo(21.43f, 21.43f, 0f, false, false, 7f, 3.5f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 1f)
                close()
            }
        }.build()
        return _ArrowUpExclamation16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpExclamation16: ImageVector? = null
