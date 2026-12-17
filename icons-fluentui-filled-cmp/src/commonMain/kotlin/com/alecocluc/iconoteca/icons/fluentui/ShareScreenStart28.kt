package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.ShareScreenStart28: ImageVector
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
                moveToRelative(10.28f, 3.84f)
                lineToRelative(3.25f, 3.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.06f, 1.07f)
                lineToRelative(-1.97f, -1.98f)
                verticalLineToRelative(7.45f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-7.45f)
                lineToRelative(-1.97f, 1.98f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(3.25f, -3.26f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, 0f)
                close()
            }
        }.build()
        return _ShareScreenStart28!!
    }

@Suppress("ObjectPropertyName")
private var _ShareScreenStart28: ImageVector? = null
