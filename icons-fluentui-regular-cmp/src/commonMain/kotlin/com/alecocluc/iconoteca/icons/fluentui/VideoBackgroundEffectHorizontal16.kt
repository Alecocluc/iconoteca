package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.VideoBackgroundEffectHorizontal16: ImageVector
    get() {
        if (_VideoBackgroundEffectHorizontal16 != null) {
            return _VideoBackgroundEffectHorizontal16!!
        }
        _VideoBackgroundEffectHorizontal16 = ImageVector.Builder(
            name = "VideoBackgroundEffectHorizontal16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1.17f, 4f)
                curveToRelative(0.28f, -0.6f, 0.88f, -1f, 1.58f, -1f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.7f, 0f, 1.3f, 0.4f, 1.58f, 1f)
                horizontalLineTo(1.17f)
                close()
                moveToRelative(4f, 2f)
                horizontalLineTo(1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(4f)
                arcToRelative(3f, 3f, 0f, false, true, 0.17f, -1f)
                close()
                moveTo(6f, 7f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, -2f)
                arcToRelative(2f, 2f, 0f, true, true, -2f, 2f)
                close()
                moveToRelative(1f, 0f)
                arcToRelative(1f, 1f, 0f, true, false, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, false, -2f, 0f)
                close()
                moveTo(5.76f, 9f)
                horizontalLineTo(1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(3.27f)
                arcToRelative(2f, 2f, 0f, false, true, 1.5f, -0.99f)
                verticalLineTo(9f)
                close()
                moveTo(4f, 12f)
                horizontalLineTo(1.17f)
                curveToRelative(0.28f, 0.6f, 0.88f, 1f, 1.58f, 1f)
                horizontalLineTo(4f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(1f, -1f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(-1f)
                verticalLineToRelative(-2f)
                horizontalLineTo(6f)
                verticalLineToRelative(2f)
                horizontalLineTo(5f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(7f, 1f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(1.25f)
                curveToRelative(0.7f, 0f, 1.3f, -0.4f, 1.58f, -1f)
                horizontalLineTo(12f)
                close()
                moveToRelative(-0.27f, -2f)
                arcToRelative(2f, 2f, 0f, false, false, -1.5f, -0.99f)
                verticalLineTo(9f)
                horizontalLineTo(15f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(-3.27f)
                close()
                moveTo(11f, 7f)
                horizontalLineToRelative(4f)
                verticalLineTo(6f)
                horizontalLineToRelative(-4.17f)
                arcTo(3f, 3f, 0f, false, true, 11f, 7f)
                close()
            }
        }.build()
        return _VideoBackgroundEffectHorizontal16!!
    }

@Suppress("ObjectPropertyName")
private var _VideoBackgroundEffectHorizontal16: ImageVector? = null
