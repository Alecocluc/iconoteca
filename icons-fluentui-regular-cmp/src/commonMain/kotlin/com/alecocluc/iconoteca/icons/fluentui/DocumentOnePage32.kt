package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentOnePage32: ImageVector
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
                arcTo(3.25f, 3.25f, 0f, false, true, 4f, 26.92f)
                verticalLineTo(5.25f)
                curveTo(4f, 3.45f, 5.46f, 2f, 7.25f, 2f)
                horizontalLineToRelative(17.5f)
                close()
                moveTo(7.25f, 4f)
                curveTo(6.56f, 4f, 6f, 4.56f, 6f, 5.25f)
                verticalLineToRelative(21.63f)
                curveToRelative(0.07f, 0.63f, 0.6f, 1.12f, 1.25f, 1.12f)
                horizontalLineToRelative(17.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(5.25f)
                curveTo(26f, 4.56f, 25.44f, 4f, 24.75f, 4f)
                horizontalLineTo(7.25f)
                close()
                moveTo(22f, 22f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(10f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(12f)
                close()
                moveToRelative(0f, -7f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(10f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(12f)
                close()
                moveToRelative(0f, -7f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(10f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -2f)
                horizontalLineToRelative(12f)
                close()
            }
        }.build()
        return _DocumentOnePage32!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentOnePage32: ImageVector? = null
