package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Pause32: ImageVector
    get() {
        if (_Pause32 != null) {
            return _Pause32!!
        }
        _Pause32 = ImageVector.Builder(
            name = "Pause32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.25f, 3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 4f, 6.25f)
                verticalLineToRelative(18.5f)
                curveTo(4f, 26.55f, 5.46f, 28f, 7.25f, 28f)
                horizontalLineToRelative(3.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(6.25f)
                curveTo(14f, 4.45f, 12.54f, 3f, 10.75f, 3f)
                horizontalLineToRelative(-3.5f)
                close()
                moveToRelative(14f, 0f)
                arcTo(3.25f, 3.25f, 0f, false, false, 18f, 6.25f)
                verticalLineToRelative(18.5f)
                curveToRelative(0f, 1.8f, 1.46f, 3.25f, 3.25f, 3.25f)
                horizontalLineToRelative(3.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(6.25f)
                curveTo(28f, 4.45f, 26.54f, 3f, 24.75f, 3f)
                horizontalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _Pause32!!
    }

@Suppress("ObjectPropertyName")
private var _Pause32: ImageVector? = null
