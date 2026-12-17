package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.StackVertical24: ImageVector
    get() {
        if (_StackVertical24 != null) {
            return _StackVertical24!!
        }
        _StackVertical24 = ImageVector.Builder(
            name = "StackVertical24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(14f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(4f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-14f)
                close()
                moveToRelative(1.5f, 7.26f)
                curveTo(5f, 13.2f, 5.6f, 13f, 6.25f, 13f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.64f, 0f, 1.24f, 0.19f, 1.75f, 0.51f)
                verticalLineToRelative(-2.26f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(2.26f)
                close()
                moveToRelative(15f, -7.26f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(2.26f)
                curveTo(5f, 8.2f, 5.6f, 8f, 6.25f, 8f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.64f, 0f, 1.24f, 0.19f, 1.75f, 0.51f)
                verticalLineTo(6.25f)
                close()
            }
        }.build()
        return _StackVertical24!!
    }

@Suppress("ObjectPropertyName")
private var _StackVertical24: ImageVector? = null
