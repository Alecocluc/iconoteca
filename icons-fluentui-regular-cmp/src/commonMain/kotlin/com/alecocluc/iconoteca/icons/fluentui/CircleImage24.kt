package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CircleImage24: ImageVector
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
                moveTo(18.75f, 9f)
                curveToRelative(1.8f, 0f, 3.25f, 1.46f, 3.25f, 3.25f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineToRelative(-6.5f)
                arcTo(3.25f, 3.25f, 0f, false, true, 9f, 18.75f)
                verticalLineToRelative(-6.5f)
                curveTo(9f, 10.45f, 10.46f, 9f, 12.25f, 9f)
                horizontalLineToRelative(6.5f)
                close()
                moveToRelative(-2.54f, 8.27f)
                arcToRelative(1f, 1f, 0f, false, false, -1.42f, 0f)
                lineToRelative(-3.13f, 3.13f)
                curveToRelative(0.19f, 0.06f, 0.38f, 0.1f, 0.59f, 0.1f)
                horizontalLineToRelative(6.5f)
                curveToRelative(0.2f, 0f, 0.4f, -0.04f, 0.59f, -0.1f)
                lineToRelative(-3.13f, -3.13f)
                close()
                moveToRelative(-3.96f, -6.77f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.2f, 0.04f, 0.4f, 0.1f, 0.59f)
                lineToRelative(3.13f, -3.13f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 3.54f, 0f)
                lineToRelative(3.13f, 3.13f)
                curveToRelative(0.06f, -0.19f, 0.1f, -0.38f, 0.1f, -0.59f)
                verticalLineToRelative(-6.5f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineToRelative(-6.5f)
                close()
                moveTo(9.5f, 2f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 7.35f, 6f)
                horizontalLineToRelative(-1.54f)
                arcTo(6f, 6f, 0f, true, false, 8f, 15.31f)
                verticalLineToRelative(1.54f)
                arcTo(7.5f, 7.5f, 0f, false, true, 9.5f, 2f)
                close()
                moveToRelative(8.5f, 9.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 0f, -2.5f)
                close()
            }
        }.build()
        return _CircleImage24!!
    }

@Suppress("ObjectPropertyName")
private var _CircleImage24: ImageVector? = null
