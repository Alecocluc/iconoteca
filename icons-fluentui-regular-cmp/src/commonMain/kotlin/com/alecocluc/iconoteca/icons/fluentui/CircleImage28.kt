package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CircleImage28: ImageVector
    get() {
        if (_CircleImage28 != null) {
            return _CircleImage28!!
        }
        _CircleImage28 = ImageVector.Builder(
            name = "CircleImage28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.75f, 11f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-7.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 11f, 21.75f)
                verticalLineToRelative(-7.5f)
                curveToRelative(0f, -1.8f, 1.46f, -3.25f, 3.25f, -3.25f)
                horizontalLineToRelative(7.5f)
                close()
                moveToRelative(-3.04f, 8.77f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 0f)
                lineToRelative(-3.63f, 3.63f)
                curveToRelative(0.19f, 0.06f, 0.38f, 0.1f, 0.59f, 0.1f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.2f, 0f, 0.4f, -0.04f, 0.59f, -0.1f)
                lineToRelative(-3.63f, -3.63f)
                close()
                moveToRelative(-4.46f, -7.27f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.2f, 0.04f, 0.4f, 0.1f, 0.59f)
                lineToRelative(3.63f, -3.63f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 3.54f, 0f)
                lineToRelative(3.63f, 3.63f)
                curveToRelative(0.06f, -0.19f, 0.1f, -0.38f, 0.1f, -0.59f)
                verticalLineToRelative(-7.5f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-7.5f)
                close()
                moveTo(11f, 2f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(6.5f, 6.5f, 0f, true, false, -7.5f, 6.42f)
                verticalLineToRelative(1.52f)
                arcTo(8f, 8f, 0f, false, true, 11f, 2f)
                close()
                moveToRelative(9.5f, 12f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, -3f)
                close()
            }
        }.build()
        return _CircleImage28!!
    }

@Suppress("ObjectPropertyName")
private var _CircleImage28: ImageVector? = null
