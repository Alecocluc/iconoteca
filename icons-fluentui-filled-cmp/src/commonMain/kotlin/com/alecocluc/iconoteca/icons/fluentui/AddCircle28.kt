package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AddCircle28: ImageVector
    get() {
        if (_AddCircle28 != null) {
            return _AddCircle28!!
        }
        _AddCircle28 = ImageVector.Builder(
            name = "AddCircle28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 2f)
                arcToRelative(12f, 12f, 0f, true, true, 0f, 24f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, -24f)
                close()
                moveToRelative(0f, 6f)
                curveToRelative(-0.38f, 0f, -0.7f, 0.28f, -0.74f, 0.65f)
                lineToRelative(-0.01f, 0.1f)
                verticalLineToRelative(4.5f)
                horizontalLineToRelative(-4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.1f, 1.5f)
                horizontalLineToRelative(4.6f)
                verticalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0.1f)
                verticalLineToRelative(-4.6f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.1f, -1.5f)
                horizontalLineToRelative(-4.6f)
                verticalLineToRelative(-4.5f)
                arcTo(0.75f, 0.75f, 0f, false, false, 14f, 8f)
                close()
            }
        }.build()
        return _AddCircle28!!
    }

@Suppress("ObjectPropertyName")
private var _AddCircle28: ImageVector? = null
