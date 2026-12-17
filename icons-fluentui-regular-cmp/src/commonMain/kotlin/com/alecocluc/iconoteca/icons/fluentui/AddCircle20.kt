package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AddCircle20: ImageVector
    get() {
        if (_AddCircle20 != null) {
            return _AddCircle20!!
        }
        _AddCircle20 = ImageVector.Builder(
            name = "AddCircle20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 10f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(3f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-3f)
                horizontalLineToRelative(-3f)
                arcTo(0.5f, 0.5f, 0f, false, true, 6f, 10f)
                close()
                moveToRelative(4f, 8f)
                arcToRelative(8f, 8f, 0f, true, false, 0f, -16f)
                arcToRelative(8f, 8f, 0f, false, false, 0f, 16f)
                close()
                moveToRelative(0f, -1f)
                arcToRelative(7f, 7f, 0f, true, true, 0f, -14f)
                arcToRelative(7f, 7f, 0f, false, true, 0f, 14f)
                close()
            }
        }.build()
        return _AddCircle20!!
    }

@Suppress("ObjectPropertyName")
private var _AddCircle20: ImageVector? = null
