package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PeopleLock24: ImageVector
    get() {
        if (_PeopleLock24 != null) {
            return _PeopleLock24!!
        }
        _PeopleLock24 = ImageVector.Builder(
            name = "PeopleLock24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 7f)
                arcToRelative(4f, 4f, 0f, true, true, -8f, 0f)
                arcToRelative(4f, 4f, 0f, false, true, 8f, 0f)
                close()
                moveToRelative(4f, 3.83f)
                arcToRelative(3.49f, 3.49f, 0f, false, true, 2.45f, -0.2f)
                arcToRelative(3f, 3f, 0f, true, false, -2.44f, 0.2f)
                close()
                moveToRelative(-2.3f, 3.3f)
                arcTo(2.5f, 2.5f, 0f, false, false, 12f, 16.5f)
                verticalLineToRelative(2.49f)
                arcTo(7.08f, 7.08f, 0f, false, true, 8f, 20f)
                curveToRelative(-6f, 0f, -6f, -4.5f, -6f, -4.5f)
                verticalLineToRelative(-0.25f)
                curveTo(2f, 14.01f, 3f, 13f, 4.25f, 13f)
                horizontalLineToRelative(7.5f)
                curveToRelative(0.83f, 0f, 1.56f, 0.45f, 1.95f, 1.13f)
                close()
                moveTo(15f, 15f)
                verticalLineToRelative(-1f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(0.5f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                verticalLineToRelative(-5f)
                curveToRelative(0f, -0.83f, 0.67f, -1.5f, 1.5f, -1.5f)
                horizontalLineToRelative(0.5f)
                close()
                moveToRelative(1.5f, -1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(-1f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                close()
                moveToRelative(2f, 5f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, 2f, 0f)
                close()
            }
        }.build()
        return _PeopleLock24!!
    }

@Suppress("ObjectPropertyName")
private var _PeopleLock24: ImageVector? = null
