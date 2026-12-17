package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BookmarkSearch24: ImageVector
    get() {
        if (_BookmarkSearch24 != null) {
            return _BookmarkSearch24!!
        }
        _BookmarkSearch24 = ImageVector.Builder(
            name = "BookmarkSearch24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.1f, 9.17f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 1.06f, -1.06f)
                lineToRelative(2.62f, 2.61f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, 1.06f)
                lineTo(19.1f, 9.17f)
                close()
                moveToRelative(0.4f, -3.67f)
                arcToRelative(3f, 3f, 0f, true, false, -6f, 0f)
                arcToRelative(3f, 3f, 0f, false, false, 6f, 0f)
                close()
                moveToRelative(-0.5f, 4.98f)
                verticalLineToRelative(10.76f)
                curveToRelative(0f, 0.62f, -0.7f, 0.97f, -1.19f, 0.61f)
                lineToRelative(-5.8f, -4.18f)
                lineToRelative(-5.82f, 4.18f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.19f, -0.6f)
                verticalLineToRelative(-15f)
                curveTo(5f, 4.45f, 6.46f, 3f, 8.25f, 3f)
                horizontalLineToRelative(3.35f)
                curveToRelative(-0.24f, 0.46f, -0.41f, 0.97f, -0.51f, 1.5f)
                horizontalLineTo(8.25f)
                curveToRelative(-0.96f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineToRelative(13.53f)
                lineToRelative(5.06f, -3.64f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.88f, 0f)
                lineToRelative(5.06f, 3.64f)
                verticalLineToRelative(-8.87f)
                curveToRelative(0.51f, -0.1f, 1f, -0.26f, 1.45f, -0.48f)
                lineToRelative(0.05f, 0.05f)
                close()
            }
        }.build()
        return _BookmarkSearch24!!
    }

@Suppress("ObjectPropertyName")
private var _BookmarkSearch24: ImageVector? = null
