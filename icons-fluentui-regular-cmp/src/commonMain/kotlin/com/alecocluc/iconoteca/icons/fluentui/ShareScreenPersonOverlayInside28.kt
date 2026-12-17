package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShareScreenPersonOverlayInside28: ImageVector
    get() {
        if (_ShareScreenPersonOverlayInside28 != null) {
            return _ShareScreenPersonOverlayInside28!!
        }
        _ShareScreenPersonOverlayInside28 = ImageVector.Builder(
            name = "ShareScreenPersonOverlayInside28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 7f)
                curveTo(5.67f, 7f, 5f, 7.67f, 5f, 8.5f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(21f, 10.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, true, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 5f, 0f)
                close()
                moveToRelative(-7f, 5f)
                verticalLineToRelative(0.25f)
                curveTo(14f, 18.1f, 15.9f, 20f, 18.25f, 20f)
                horizontalLineToRelative(0.5f)
                curveTo(21.1f, 20f, 23f, 18.1f, 23f, 15.75f)
                verticalLineToRelative(-0.25f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-6f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                close()
                moveTo(5.75f, 4f)
                arcTo(3.75f, 3.75f, 0f, false, false, 2f, 7.75f)
                verticalLineToRelative(12.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 5.75f, 24f)
                horizontalLineToRelative(16.5f)
                arcTo(3.75f, 3.75f, 0f, false, false, 26f, 20.25f)
                verticalLineTo(7.75f)
                arcTo(3.75f, 3.75f, 0f, false, false, 22.25f, 4f)
                horizontalLineTo(5.75f)
                close()
                moveTo(3.5f, 7.75f)
                curveToRelative(0f, -1.24f, 1.01f, -2.25f, 2.25f, -2.25f)
                horizontalLineToRelative(16.5f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(12.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(5.75f)
                curveToRelative(-1.24f, 0f, -2.25f, -1f, -2.25f, -2.25f)
                verticalLineTo(7.75f)
                close()
            }
        }.build()
        return _ShareScreenPersonOverlayInside28!!
    }

@Suppress("ObjectPropertyName")
private var _ShareScreenPersonOverlayInside28: ImageVector? = null
