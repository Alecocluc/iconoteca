package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentOnePage32: ImageVector
    get() {
        if (_DocumentOnePage32 != null) {
            return _DocumentOnePage32!!
        }
        _DocumentOnePage32 = ImageVector.Builder(
            name = "DocumentOnePage32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24.75f, 2f)
                curveTo(26.55f, 2f, 28f, 3.46f, 28f, 5.25f)
                verticalLineToRelative(21.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(7.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 4f, 26.75f)
                verticalLineTo(5.25f)
                curveTo(4f, 3.45f, 5.46f, 2f, 7.25f, 2f)
                horizontalLineToRelative(17.5f)
                close()
                moveTo(10f, 22f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(10f)
                close()
                moveToRelative(0f, -7f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(10f)
                close()
                moveToRelative(0f, -7f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                horizontalLineToRelative(12f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineTo(10f)
                close()
            }
        }.build()
        return _DocumentOnePage32!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentOnePage32: ImageVector? = null
