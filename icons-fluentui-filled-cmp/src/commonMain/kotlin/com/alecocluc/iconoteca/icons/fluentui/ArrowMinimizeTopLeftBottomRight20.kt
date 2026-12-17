package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowMinimizeTopLeftBottomRight20: ImageVector
    get() {
        if (_ArrowMinimizeTopLeftBottomRight20 != null) {
            return _ArrowMinimizeTopLeftBottomRight20!!
        }
        _ArrowMinimizeTopLeftBottomRight20 = ImageVector.Builder(
            name = "ArrowMinimizeTopLeftBottomRight20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.25f, 11f)
                horizontalLineToRelative(0.1f)
                curveToRelative(0.37f, 0.06f, 0.65f, 0.37f, 0.65f, 0.75f)
                verticalLineToRelative(0.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, 0.65f)
                horizontalLineToRelative(-2.69f)
                lineToRelative(4.47f, 4.47f)
                lineToRelative(0.07f, 0.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.13f, 0.98f)
                lineToRelative(-4.47f, -4.47f)
                verticalLineToRelative(2.79f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, -0.1f)
                verticalLineToRelative(-4.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.75f, -0.65f)
                horizontalLineToRelative(4.5f)
                close()
                moveTo(1.97f, 1.97f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineTo(8f, 6.94f)
                verticalLineTo(3.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0.1f)
                verticalLineToRelative(5.1f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, 0.65f)
                horizontalLineToRelative(-5.1f)
                arcTo(0.75f, 0.75f, 0f, false, true, 3f, 8.74f)
                verticalLineToRelative(-0.1f)
                arcTo(0.75f, 0.75f, 0f, false, true, 3.76f, 8f)
                horizontalLineToRelative(3.19f)
                lineTo(1.97f, 3.03f)
                lineToRelative(-0.07f, -0.08f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.07f, -0.98f)
                close()
            }
        }.build()
        return _ArrowMinimizeTopLeftBottomRight20!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowMinimizeTopLeftBottomRight20: ImageVector? = null
