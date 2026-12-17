package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Router20: ImageVector
    get() {
        if (_Router20 != null) {
            return _Router20!!
        }
        _Router20 = ImageVector.Builder(
            name = "Router20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 9.5f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, 13f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                arcToRelative(7.5f, 7.5f, 0f, false, false, -15f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                close()
                moveToRelative(6.5f, -4f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                arcToRelative(5f, 5f, 0f, false, true, 10f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                arcToRelative(4f, 4f, 0f, false, false, -4f, -4f)
                close()
                moveTo(7.75f, 9.25f)
                arcToRelative(2.25f, 2.25f, 0f, true, true, 2.75f, 2.2f)
                verticalLineTo(13f)
                horizontalLineToRelative(4f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, 5f)
                horizontalLineToRelative(-9f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 0f, -5f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-1.56f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -1.75f, -2.19f)
                close()
                moveTo(10f, 8f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                arcTo(1.25f, 1.25f, 0f, false, false, 10f, 8f)
                close()
                moveToRelative(-4.5f, 6f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                horizontalLineToRelative(9f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineToRelative(-9f)
                close()
            }
        }.build()
        return _Router20!!
    }

@Suppress("ObjectPropertyName")
private var _Router20: ImageVector? = null
