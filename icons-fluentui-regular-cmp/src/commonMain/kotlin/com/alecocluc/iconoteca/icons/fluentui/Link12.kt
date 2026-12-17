package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Link12: ImageVector
    get() {
        if (_Link12 != null) {
            return _Link12!!
        }
        _Link12 = ImageVector.Builder(
            name = "Link12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 5.4f)
                arcTo(2.4f, 2.4f, 0f, false, true, 4.4f, 3f)
                horizontalLineToRelative(0.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-0.1f)
                curveTo(3.63f, 4f, 3f, 4.63f, 3f, 5.4f)
                verticalLineToRelative(0.2f)
                curveTo(3f, 6.37f, 3.63f, 7f, 4.4f, 7f)
                horizontalLineToRelative(0.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-0.1f)
                arcTo(2.4f, 2.4f, 0f, false, true, 2f, 5.6f)
                verticalLineToRelative(-0.2f)
                close()
                moveToRelative(8f, 0f)
                arcTo(2.4f, 2.4f, 0f, false, false, 7.6f, 3f)
                horizontalLineToRelative(-0.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.1f)
                curveTo(8.37f, 4f, 9f, 4.63f, 9f, 5.4f)
                verticalLineToRelative(0.2f)
                curveTo(9f, 6.37f, 8.37f, 7f, 7.6f, 7f)
                horizontalLineToRelative(-0.1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(0.1f)
                arcTo(2.4f, 2.4f, 0f, false, false, 10f, 5.6f)
                verticalLineToRelative(-0.2f)
                close()
                moveTo(4.5f, 5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
            }
        }.build()
        return _Link12!!
    }

@Suppress("ObjectPropertyName")
private var _Link12: ImageVector? = null
