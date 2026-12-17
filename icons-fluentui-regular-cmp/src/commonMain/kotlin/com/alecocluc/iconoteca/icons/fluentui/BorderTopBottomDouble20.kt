package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BorderTopBottomDouble20: ImageVector
    get() {
        if (_BorderTopBottomDouble20 != null) {
            return _BorderTopBottomDouble20!!
        }
        _BorderTopBottomDouble20 = ImageVector.Builder(
            name = "BorderTopBottomDouble20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.05f, 5.41f)
                arcTo(3f, 3f, 0f, false, true, 6f, 3f)
                horizontalLineToRelative(8f)
                arcToRelative(3f, 3f, 0f, false, true, 2.95f, 2.41f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.4f, 0.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.6f, -0.47f)
                arcTo(2f, 2f, 0f, false, false, 14f, 4f)
                horizontalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -1.95f, 1.6f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.6f, 0.4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.4f, -0.59f)
                close()
                moveTo(16.5f, 12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                close()
                moveToRelative(-13f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-13f)
                close()
                moveTo(3f, 14.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-13f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
                moveToRelative(0f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(3f)
                close()
            }
        }.build()
        return _BorderTopBottomDouble20!!
    }

@Suppress("ObjectPropertyName")
private var _BorderTopBottomDouble20: ImageVector? = null
