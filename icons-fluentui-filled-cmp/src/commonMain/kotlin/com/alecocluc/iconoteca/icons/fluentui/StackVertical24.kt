package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StackVertical24: ImageVector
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
                verticalLineTo(20f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-3.75f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(6.25f)
                curveTo(5.56f, 15f, 5f, 15.56f, 5f, 16.25f)
                verticalLineTo(20f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineTo(6.25f)
                close()
                moveToRelative(2f, 7f)
                curveToRelative(0.38f, -0.16f, 0.8f, -0.25f, 1.25f, -0.25f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.44f, 0f, 0.87f, 0.09f, 1.25f, 0.25f)
                verticalLineToRelative(-2f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(6.25f)
                curveTo(5.56f, 10f, 5f, 10.56f, 5f, 11.25f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(14f, -7f)
                curveTo(19f, 5.56f, 18.44f, 5f, 17.75f, 5f)
                horizontalLineTo(6.25f)
                curveTo(5.56f, 5f, 5f, 5.56f, 5f, 6.25f)
                verticalLineToRelative(2f)
                curveToRelative(0.38f, -0.16f, 0.8f, -0.25f, 1.25f, -0.25f)
                horizontalLineToRelative(11.5f)
                curveToRelative(0.44f, 0f, 0.87f, 0.09f, 1.25f, 0.25f)
                verticalLineToRelative(-2f)
                close()
            }
        }.build()
        return _StackVertical24!!
    }

@Suppress("ObjectPropertyName")
private var _StackVertical24: ImageVector? = null
