package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowMinimizeTopLeftBottomRight16: ImageVector
    get() {
        if (_ArrowMinimizeTopLeftBottomRight16 != null) {
            return _ArrowMinimizeTopLeftBottomRight16!!
        }
        _ArrowMinimizeTopLeftBottomRight16 = ImageVector.Builder(
            name = "ArrowMinimizeTopLeftBottomRight16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.75f, 9f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-1.19f)
                lineToRelative(2.22f, 2.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineToRelative(-2.22f, -2.22f)
                verticalLineToRelative(1.19f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineTo(9.8f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.8f, -0.8f)
                horizontalLineTo(12.75f)
                close()
                moveTo(2.22f, 2.22f)
                curveToRelative(0.3f, -0.3f, 0.77f, -0.3f, 1.06f, 0f)
                lineTo(5.5f, 4.44f)
                verticalLineTo(3.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.5f, 0f)
                verticalLineTo(6.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.8f, 0.8f)
                horizontalLineTo(3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(1.19f)
                lineTo(2.22f, 3.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.06f)
                close()
            }
        }.build()
        return _ArrowMinimizeTopLeftBottomRight16!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowMinimizeTopLeftBottomRight16: ImageVector? = null
