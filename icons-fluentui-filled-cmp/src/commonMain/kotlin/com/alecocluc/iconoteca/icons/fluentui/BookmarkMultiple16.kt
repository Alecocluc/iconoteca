package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BookmarkMultiple16: ImageVector
    get() {
        if (_BookmarkMultiple16 != null) {
            return _BookmarkMultiple16!!
        }
        _BookmarkMultiple16 = ImageVector.Builder(
            name = "BookmarkMultiple16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.65f, 2f)
                horizontalLineToRelative(6.25f)
                curveToRelative(1.16f, 0f, 2.1f, 0.94f, 2.1f, 2.1f)
                verticalLineToRelative(8.98f)
                curveToRelative(0.6f, -0.3f, 1f, -0.9f, 1f, -1.61f)
                verticalLineTo(4.1f)
                arcTo(3.1f, 3.1f, 0f, false, false, 10.9f, 1f)
                horizontalLineTo(6.27f)
                curveToRelative(-0.71f, 0f, -1.32f, 0.4f, -1.62f, 1f)
                close()
                moveToRelative(0.15f, 1f)
                curveTo(3.8f, 3f, 3f, 3.8f, 3f, 4.8f)
                verticalLineToRelative(9.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.72f, 0.45f)
                lineToRelative(3.78f, -1.9f)
                lineToRelative(3.78f, 1.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.72f, -0.45f)
                verticalLineTo(4.8f)
                curveToRelative(0f, -1f, -0.8f, -1.8f, -1.8f, -1.8f)
                horizontalLineTo(4.8f)
                close()
            }
        }.build()
        return _BookmarkMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkMultiple16: ImageVector? = null
