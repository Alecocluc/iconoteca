package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonInfo16: ImageVector
    get() {
        if (_PersonInfo16 != null) {
            return _PersonInfo16!!
        }
        _PersonInfo16 = ImageVector.Builder(
            name = "PersonInfo16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.63f, 5.07f)
                arcToRelative(5.5f, 5.5f, 0f, false, false, -3.3f, 1.85f)
                arcToRelative(2.75f, 2.75f, 0f, true, true, 3.3f, -1.85f)
                close()
                moveTo(5.6f, 8f)
                arcToRelative(5.48f, 5.48f, 0f, false, false, 0.62f, 5.96f)
                curveTo(3.55f, 13.66f, 2f, 11.8f, 2f, 10f)
                verticalLineToRelative(-0.5f)
                curveTo(2f, 8.67f, 2.67f, 8f, 3.5f, 8f)
                horizontalLineToRelative(2.1f)
                close()
                moveToRelative(4.28f, 0.5f)
                arcToRelative(0.62f, 0.62f, 0f, true, true, 1.24f, 0f)
                arcToRelative(0.62f, 0.62f, 0f, false, true, -1.24f, 0f)
                close()
                moveToRelative(1.12f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(-5f, -2f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -9f, 0f)
                close()
                moveToRelative(1f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -7f, 0f)
                close()
            }
        }.build()
        return _PersonInfo16!!
    }

@Suppress("ObjectPropertyName")
private var _PersonInfo16: ImageVector? = null
