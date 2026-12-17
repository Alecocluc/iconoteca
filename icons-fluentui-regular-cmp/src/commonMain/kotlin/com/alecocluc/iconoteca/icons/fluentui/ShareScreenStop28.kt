package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShareScreenStop28: ImageVector
    get() {
        if (_ShareScreenStop28 != null) {
            return _ShareScreenStop28!!
        }
        _ShareScreenStop28 = ImageVector.Builder(
            name = "ShareScreenStop28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.28f, 10.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, 1.06f)
                lineTo(12.94f, 14f)
                lineToRelative(-2.72f, 2.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 1.06f)
                lineTo(14f, 15.06f)
                lineToRelative(2.72f, 2.72f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineTo(15.06f, 14f)
                lineToRelative(2.72f, -2.72f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineTo(14f, 12.94f)
                lineToRelative(-2.72f, -2.72f)
                close()
                moveTo(4.25f, 5f)
                curveTo(3.01f, 5f, 2f, 6f, 2f, 7.25f)
                verticalLineToRelative(13.5f)
                curveTo(2f, 21.99f, 3f, 23f, 4.25f, 23f)
                horizontalLineToRelative(19.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineTo(7.25f)
                curveTo(26f, 6f, 25f, 5f, 23.75f, 5f)
                horizontalLineTo(4.25f)
                close()
                moveTo(3.5f, 7.25f)
                curveToRelative(0f, -0.42f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(19.5f)
                curveToRelative(0.41f, 0f, 0.75f, 0.33f, 0.75f, 0.75f)
                verticalLineToRelative(13.5f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(7.25f)
                close()
            }
        }.build()
        return _ShareScreenStop28!!
    }

@Suppress("ObjectPropertyName")
private var _ShareScreenStop28: ImageVector? = null
