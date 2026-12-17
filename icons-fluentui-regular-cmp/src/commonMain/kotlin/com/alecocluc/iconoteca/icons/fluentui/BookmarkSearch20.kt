package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BookmarkSearch20: ImageVector
    get() {
        if (_BookmarkSearch20 != null) {
            return _BookmarkSearch20!!
        }
        _BookmarkSearch20 = ImageVector.Builder(
            name = "BookmarkSearch20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.6f, 7.3f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(2.55f, 2.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(15.6f, 7.3f)
                close()
                moveToRelative(0.4f, -2.8f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 5f, 0f)
                close()
                moveToRelative(0f, 4.62f)
                verticalLineToRelative(8.38f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.8f, 0.4f)
                lineTo(10f, 14.12f)
                lineTo(4.8f, 17.9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.8f, -0.4f)
                verticalLineToRelative(-13f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 2f)
                horizontalLineToRelative(3.26f)
                curveToRelative(-0.2f, 0.3f, -0.38f, 0.64f, -0.5f, 1f)
                horizontalLineTo(6.5f)
                curveTo(5.67f, 3f, 5f, 3.67f, 5f, 4.5f)
                verticalLineToRelative(12.02f)
                lineToRelative(4.7f, -3.42f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.6f, 0f)
                lineToRelative(4.7f, 3.42f)
                verticalLineTo(8.74f)
                curveToRelative(0.15f, -0.05f, 0.3f, -0.11f, 0.44f, -0.18f)
                lineToRelative(0.56f, 0.56f)
                close()
            }
        }.build()
        return _BookmarkSearch20!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkSearch20: ImageVector? = null
