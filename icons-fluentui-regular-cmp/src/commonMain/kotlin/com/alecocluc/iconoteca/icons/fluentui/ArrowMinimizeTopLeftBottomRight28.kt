package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ArrowMinimizeTopLeftBottomRight28: ImageVector
    get() {
        if (_ArrowMinimizeTopLeftBottomRight28 != null) {
            return _ArrowMinimizeTopLeftBottomRight28!!
        }
        _ArrowMinimizeTopLeftBottomRight28 = ImageVector.Builder(
            name = "ArrowMinimizeTopLeftBottomRight28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(23.75f, 15f)
                horizontalLineToRelative(0.1f)
                curveToRelative(0.37f, 0.06f, 0.65f, 0.37f, 0.65f, 0.75f)
                verticalLineToRelative(0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, 0.65f)
                horizontalLineToRelative(-6.19f)
                lineToRelative(7.97f, 7.97f)
                lineToRelative(0.07f, 0.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.13f, 0.98f)
                lineToRelative(-7.97f, -7.97f)
                verticalLineToRelative(6.29f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, -0.1f)
                verticalLineToRelative(-8.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.75f, -0.65f)
                horizontalLineToRelative(8f)
                close()
                moveTo(2.47f, 2.47f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineToRelative(7.97f, 7.97f)
                verticalLineTo(4.15f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0.1f)
                verticalLineToRelative(8.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, 0.65f)
                horizontalLineToRelative(-8.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.65f, -0.75f)
                verticalLineToRelative(-0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.75f, -0.65f)
                horizontalLineToRelative(6.19f)
                lineTo(2.47f, 3.53f)
                lineToRelative(-0.07f, -0.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.07f, -0.98f)
                close()
            }
        }.build()
        return _ArrowMinimizeTopLeftBottomRight28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowMinimizeTopLeftBottomRight28: ImageVector? = null
