package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BorderBottomDouble20: ImageVector
    get() {
        if (_BorderBottomDouble20 != null) {
            return _BorderBottomDouble20!!
        }
        _BorderBottomDouble20 = ImageVector.Builder(
            name = "BorderBottomDouble20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(4.05f, 5.54f)
                arcToRelative(2f, 2f, 0f, false, true, 1.55f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.4f, -0.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.66f, -0.38f)
                arcToRelative(3f, 3f, 0f, false, false, -2.29f, 2.34f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.4f, 0.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.6f, -0.47f)
                close()
                moveTo(14.6f, 3.05f)
                arcToRelative(3f, 3f, 0f, false, true, 2.36f, 2.36f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.4f, 0.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.6f, -0.47f)
                arcToRelative(2f, 2f, 0f, false, false, -1.55f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.4f, -0.59f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.6f, -0.4f)
                close()
                moveTo(16.5f, 12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                close()
                moveTo(3f, 11.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(3f)
                close()
                moveToRelative(0f, 5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(0.5f, -2.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-13f)
                close()
            }
        }.build()
        return _BorderBottomDouble20!!
    }

@Suppress("ObjectPropertyName")
private var _BorderBottomDouble20: ImageVector? = null
