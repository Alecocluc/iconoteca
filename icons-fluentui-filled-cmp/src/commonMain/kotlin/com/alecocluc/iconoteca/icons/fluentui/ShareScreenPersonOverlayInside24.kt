package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShareScreenPersonOverlayInside24: ImageVector
    get() {
        if (_ShareScreenPersonOverlayInside24 != null) {
            return _ShareScreenPersonOverlayInside24!!
        }
        _ShareScreenPersonOverlayInside24 = ImageVector.Builder(
            name = "ShareScreenPersonOverlayInside24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 7.25f)
                curveTo(2f, 5.45f, 3.46f, 4f, 5.25f, 4f)
                horizontalLineToRelative(13.5f)
                curveTo(20.55f, 4f, 22f, 5.46f, 22f, 7.25f)
                verticalLineToRelative(9.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(5.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 2f, 16.75f)
                verticalLineToRelative(-9.5f)
                close()
                moveTo(16f, 12f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 4f)
                close()
                moveTo(5f, 8f)
                verticalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(5f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                close()
                moveToRelative(9f, 5f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(0.25f)
                arcTo(2.75f, 2.75f, 0f, false, false, 15.75f, 17f)
                horizontalLineToRelative(0.5f)
                arcTo(2.75f, 2.75f, 0f, false, false, 19f, 14.25f)
                verticalLineTo(14f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-4f)
                close()
            }
        }.build()
        return _ShareScreenPersonOverlayInside24!!
    }

@Suppress("ObjectPropertyName")
private var _ShareScreenPersonOverlayInside24: ImageVector? = null
