package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Link16: ImageVector
    get() {
        if (_Link16 != null) {
            return _Link16!!
        }
        _Link16 = ImageVector.Builder(
            name = "Link16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.75f, 4f)
                horizontalLineToRelative(0.52f)
                arcToRelative(3.74f, 3.74f, 0f, false, true, 0.2f, 7.5f)
                horizontalLineToRelative(-0.71f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.12f, -1.49f)
                horizontalLineToRelative(0.1f)
                lineToRelative(0.53f, -0.01f)
                curveToRelative(1.23f, 0f, 2.23f, -1f, 2.23f, -2.25f)
                curveToRelative(0f, -1.2f, -0.92f, -2.17f, -2.08f, -2.24f)
                lineToRelative(-0.15f, -0.01f)
                horizontalLineToRelative(-0.52f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(0.62f)
                horizontalLineToRelative(-0.52f)
                close()
                moveToRelative(-4f, 0f)
                horizontalLineToRelative(0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineToRelative(-0.6f)
                arcTo(2.25f, 2.25f, 0f, false, false, 5.6f, 10f)
                horizontalLineToRelative(0.65f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineToRelative(-0.6f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -0.2f, -7.5f)
                horizontalLineToRelative(0.7f)
                horizontalLineToRelative(-0.5f)
                close()
                moveToRelative(0f, 3f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.1f, 1.5f)
                horizontalLineToRelative(-4.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.1f, -1.5f)
                horizontalLineToRelative(4.6f)
                horizontalLineToRelative(-4.5f)
                close()
            }
        }.build()
        return _Link16!!
    }

@Suppress("ObjectPropertyName")
private var _Link16: ImageVector? = null
