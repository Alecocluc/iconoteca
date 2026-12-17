package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowUpExclamation24: ImageVector
    get() {
        if (_ArrowUpExclamation24 != null) {
            return _ArrowUpExclamation24!!
        }
        _ArrowUpExclamation24 = ImageVector.Builder(
            name = "ArrowUpExclamation24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(18f, 4.56f)
                verticalLineToRelative(16.69f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(4.56f)
                lineToRelative(-2.22f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(3.5f, -3.5f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(3.5f, 3.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.06f)
                lineTo(18f, 4.56f)
                close()
                moveTo(3.12f, 5.88f)
                arcToRelative(3.88f, 3.88f, 0f, true, true, 7.76f, 0f)
                curveToRelative(0f, 2.95f, -1.2f, 6.56f, -1.82f, 8.2f)
                arcTo(2.19f, 2.19f, 0f, false, true, 7f, 15.5f)
                curveToRelative(-0.9f, 0f, -1.74f, -0.55f, -2.06f, -1.42f)
                curveToRelative(-0.6f, -1.65f, -1.82f, -5.28f, -1.82f, -8.2f)
                close()
                moveTo(4.5f, 19.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, 5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -5f, 0f)
                close()
            }
        }.build()
        return _ArrowUpExclamation24!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowUpExclamation24: ImageVector? = null
