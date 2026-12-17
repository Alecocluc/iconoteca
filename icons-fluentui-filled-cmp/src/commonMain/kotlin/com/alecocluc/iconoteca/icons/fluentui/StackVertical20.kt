package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StackVertical20: ImageVector
    get() {
        if (_StackVertical20 != null) {
            return _StackVertical20!!
        }
        _StackVertical20 = ImageVector.Builder(
            name = "StackVertical20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 5.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 5.5f, 3f)
                horizontalLineToRelative(9f)
                arcTo(2.5f, 2.5f, 0f, false, true, 17f, 5.5f)
                verticalLineToRelative(10.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(13.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(2.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(5.5f)
                close()
                moveToRelative(1.5f, 5.7f)
                curveToRelative(0.3f, -0.13f, 0.64f, -0.2f, 1f, -0.2f)
                horizontalLineToRelative(9f)
                curveToRelative(0.36f, 0f, 0.7f, 0.07f, 1f, 0.2f)
                verticalLineTo(9.5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(1.7f)
                close()
                moveToRelative(11f, -5.7f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-9f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(1.7f)
                curveToRelative(0.3f, -0.13f, 0.64f, -0.2f, 1f, -0.2f)
                horizontalLineToRelative(9f)
                curveToRelative(0.36f, 0f, 0.7f, 0.07f, 1f, 0.2f)
                verticalLineTo(5.5f)
                close()
            }
        }.build()
        return _StackVertical20!!
    }

@Suppress("ObjectPropertyName")
private var _StackVertical20: ImageVector? = null
