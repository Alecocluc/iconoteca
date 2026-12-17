package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ShareScreenStart28: ImageVector
    get() {
        if (_ShareScreenStart28 != null) {
            return _ShareScreenStart28!!
        }
        _ShareScreenStart28 = ImageVector.Builder(
            name = "ShareScreenStart28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 7.25f)
                curveTo(2f, 6f, 3f, 5f, 4.25f, 5f)
                horizontalLineToRelative(19.5f)
                curveTo(24.99f, 5f, 26f, 6f, 26f, 7.25f)
                verticalLineToRelative(13.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineTo(4.25f)
                curveTo(3.01f, 23f, 2f, 22f, 2f, 20.75f)
                verticalLineTo(7.25f)
                close()
                moveToRelative(2.25f, -0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(13.5f)
                curveToRelative(0f, 0.41f, 0.34f, 0.75f, 0.75f, 0.75f)
                horizontalLineToRelative(19.5f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(7.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, -0.75f)
                horizontalLineTo(4.25f)
                close()
                moveTo(14f, 8.62f)
                curveToRelative(0.2f, 0f, 0.39f, 0.08f, 0.53f, 0.22f)
                lineToRelative(3.25f, 3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.07f)
                lineToRelative(-1.97f, -1.98f)
                verticalLineToRelative(7.45f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                verticalLineToRelative(-7.45f)
                lineToRelative(-1.97f, 1.98f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(3.25f, -3.26f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.53f, -0.22f)
                close()
            }
        }.build()
        return _ShareScreenStart28!!
    }

@Suppress("ObjectPropertyName")
private var _ShareScreenStart28: ImageVector? = null
