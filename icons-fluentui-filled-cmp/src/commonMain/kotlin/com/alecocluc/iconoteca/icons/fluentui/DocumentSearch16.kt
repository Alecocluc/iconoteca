package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentSearch16: ImageVector
    get() {
        if (_DocumentSearch16 != null) {
            return _DocumentSearch16!!
        }
        _DocumentSearch16 = ImageVector.Builder(
            name = "DocumentSearch16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 1f)
                verticalLineToRelative(3.5f)
                curveTo(8f, 5.33f, 8.67f, 6f, 9.5f, 6f)
                horizontalLineTo(13f)
                verticalLineToRelative(7.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-0.59f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.35f, -1.56f)
                lineToRelative(-2f, -2f)
                arcTo(4.5f, 4.5f, 0f, false, false, 3f, 5.26f)
                verticalLineTo(2.5f)
                curveTo(3f, 1.67f, 3.67f, 1f, 4.5f, 1f)
                horizontalLineTo(8f)
                close()
                moveToRelative(1f, 0.25f)
                verticalLineTo(4.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3.25f)
                lineTo(9f, 1.25f)
                close()
                moveTo(6.6f, 12.3f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 0.7f, -0.7f)
                lineToRelative(2.55f, 2.55f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineTo(6.6f, 12.3f)
                close()
                moveTo(7f, 9.5f)
                arcToRelative(2.5f, 2.5f, 0f, true, false, -5f, 0f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 5f, 0f)
                close()
            }
        }.build()
        return _DocumentSearch16!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentSearch16: ImageVector? = null
