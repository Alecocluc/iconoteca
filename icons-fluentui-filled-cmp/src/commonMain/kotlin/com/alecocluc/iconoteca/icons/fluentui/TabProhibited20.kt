package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TabProhibited20: ImageVector
    get() {
        if (_TabProhibited20 != null) {
            return _TabProhibited20!!
        }
        _TabProhibited20 = ImageVector.Builder(
            name = "TabProhibited20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 5.25f)
                curveTo(3f, 4.01f, 4f, 3f, 5.25f, 3f)
                horizontalLineToRelative(9.5f)
                curveTo(15.99f, 3f, 17f, 4f, 17f, 5.25f)
                verticalLineTo(9.6f)
                arcToRelative(5.46f, 5.46f, 0f, false, false, -1.5f, -0.5f)
                verticalLineTo(5.24f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineToRelative(-9.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(3.84f)
                curveToRelative(0.1f, 0.53f, 0.27f, 1.03f, 0.51f, 1.5f)
                horizontalLineTo(5.25f)
                curveTo(4.01f, 17f, 3f, 16f, 3f, 14.75f)
                verticalLineToRelative(-9.5f)
                close()
                moveTo(14.5f, 19f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 0f, 9f)
                close()
                moveToRelative(0f, -8f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -2.8f, 5.6f)
                lineToRelative(4.9f, -4.9f)
                arcToRelative(3.48f, 3.48f, 0f, false, false, -2.1f, -0.7f)
                close()
                moveToRelative(-2.1f, 6.3f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 4.9f, -4.9f)
                lineToRelative(-4.9f, 4.9f)
                close()
            }
        }.build()
        return _TabProhibited20!!
    }

@Suppress("ObjectPropertyName")
private var _TabProhibited20: ImageVector? = null
