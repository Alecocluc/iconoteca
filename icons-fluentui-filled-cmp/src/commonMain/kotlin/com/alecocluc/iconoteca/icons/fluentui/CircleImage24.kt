package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.CircleImage24: ImageVector
    get() {
        if (_CircleImage24 != null) {
            return _CircleImage24!!
        }
        _CircleImage24 = ImageVector.Builder(
            name = "CircleImage24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.8f, 17.27f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                lineToRelative(4.26f, 4.25f)
                curveToRelative(-0.5f, 0.3f, -1.08f, 0.48f, -1.71f, 0.48f)
                horizontalLineToRelative(-6.5f)
                curveToRelative(-0.63f, 0f, -1.21f, -0.18f, -1.7f, -0.48f)
                lineToRelative(4.24f, -4.25f)
                close()
                moveTo(18.74f, 9f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.63f, -0.18f, 1.21f, -0.48f, 1.7f)
                lineToRelative(-4.25f, -4.24f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -3.54f, 0f)
                lineToRelative(-4.25f, 4.25f)
                curveToRelative(-0.3f, -0.5f, -0.48f, -1.08f, -0.48f, -1.71f)
                verticalLineToRelative(-6.5f)
                curveTo(9f, 10.45f, 10.46f, 9f, 12.25f, 9f)
                horizontalLineToRelative(6.5f)
                close()
                moveTo(9.5f, 2f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 7.35f, 6f)
                horizontalLineToRelative(-4.6f)
                arcTo(4.25f, 4.25f, 0f, false, false, 8f, 12.25f)
                verticalLineToRelative(4.6f)
                arcTo(7.5f, 7.5f, 0f, false, true, 9.5f, 2f)
                close()
                moveToRelative(8.5f, 9.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                close()
            }
        }.build()
        return _CircleImage24!!
    }

@Suppress("ObjectPropertyName")
private var _CircleImage24: ImageVector? = null
