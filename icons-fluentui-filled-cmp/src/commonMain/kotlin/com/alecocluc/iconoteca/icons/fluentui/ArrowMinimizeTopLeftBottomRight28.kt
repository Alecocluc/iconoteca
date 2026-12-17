package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ArrowMinimizeTopLeftBottomRight28: ImageVector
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
                moveTo(24f, 15f)
                horizontalLineToRelative(0.12f)
                arcToRelative(1f, 1f, 0f, false, true, 0.88f, 1f)
                verticalLineToRelative(0.12f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 0.88f)
                horizontalLineToRelative(-5.59f)
                lineToRelative(7.3f, 7.3f)
                lineToRelative(0.08f, 0.09f)
                arcToRelative(1f, 1f, 0f, false, true, -1.5f, 1.32f)
                lineTo(17f, 18.4f)
                verticalLineToRelative(5.71f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, -0.12f)
                verticalLineToRelative(-8.12f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -0.88f)
                horizontalLineToRelative(8f)
                close()
                moveTo(2.3f, 2.3f)
                arcToRelative(1f, 1f, 0f, false, true, 1.4f, 0f)
                lineTo(11f, 9.57f)
                verticalLineToRelative(-5.7f)
                arcTo(1f, 1f, 0f, false, true, 13f, 4f)
                verticalLineToRelative(8.12f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 0.88f)
                horizontalLineTo(3.88f)
                arcTo(1f, 1f, 0f, false, true, 3f, 12f)
                verticalLineToRelative(-0.12f)
                arcTo(1f, 1f, 0f, false, true, 4f, 11f)
                horizontalLineToRelative(5.59f)
                lineToRelative(-7.3f, -7.3f)
                lineToRelative(-0.08f, -0.09f)
                arcToRelative(1f, 1f, 0f, false, true, 0.08f, -1.32f)
                close()
            }
        }.build()
        return _ArrowMinimizeTopLeftBottomRight28!!
    }

@Suppress("ObjectPropertyName")
private var _ArrowMinimizeTopLeftBottomRight28: ImageVector? = null
