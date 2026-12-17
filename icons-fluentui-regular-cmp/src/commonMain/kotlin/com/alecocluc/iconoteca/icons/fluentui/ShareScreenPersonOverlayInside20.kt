package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShareScreenPersonOverlayInside20: ImageVector
    get() {
        if (_ShareScreenPersonOverlayInside20 != null) {
            return _ShareScreenPersonOverlayInside20!!
        }
        _ShareScreenPersonOverlayInside20 = ImageVector.Builder(
            name = "ShareScreenPersonOverlayInside20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 9f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, -3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                close()
                moveTo(11f, 11f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(1f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-1f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-1f)
                close()
                moveTo(5f, 6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(7f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(5f)
                close()
                moveToRelative(-0.25f, -2f)
                arcTo(2.75f, 2.75f, 0f, false, false, 2f, 6.75f)
                verticalLineToRelative(6.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 4.75f, 16f)
                horizontalLineToRelative(10.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 18f, 13.25f)
                verticalLineToRelative(-6.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 15.25f, 4f)
                horizontalLineTo(4.75f)
                close()
                moveTo(3f, 6.75f)
                curveTo(3f, 5.78f, 3.78f, 5f, 4.75f, 5f)
                horizontalLineToRelative(10.5f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(6.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(4.75f)
                curveTo(3.78f, 15f, 3f, 14.22f, 3f, 13.25f)
                verticalLineToRelative(-6.5f)
                close()
            }
        }.build()
        return _ShareScreenPersonOverlayInside20!!
    }

@Suppress("ObjectPropertyName")
private var _ShareScreenPersonOverlayInside20: ImageVector? = null
