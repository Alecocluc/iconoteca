package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Brain32: ImageVector
    get() {
        if (_Brain32 != null) {
            return _Brain32!!
        }
        _Brain32 = ImageVector.Builder(
            name = "Brain32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.38f, 2f)
                curveToRelative(0.97f, 0f, 1.87f, 0.3f, 2.62f, 0.82f)
                verticalLineTo(29f)
                curveToRelative(-0.84f, 0.63f, -1.87f, 1f, -3f, 1f)
                horizontalLineToRelative(-0.31f)
                arcToRelative(5f, 5f, 0f, false, true, -4.77f, -3.5f)
                lineToRelative(-0.17f, -0.55f)
                arcTo(5.5f, 5.5f, 0f, false, true, 2f, 20.5f)
                verticalLineTo(20f)
                arcToRelative(6f, 6f, 0f, false, true, 2.86f, -5.11f)
                arcTo(4.99f, 4.99f, 0f, false, true, 7.79f, 6f)
                curveToRelative(0.3f, -2.26f, 2.24f, -4f, 4.58f, -4f)
                close()
                moveToRelative(7.24f, 0f)
                arcToRelative(4.62f, 4.62f, 0f, false, true, 4.59f, 4f)
                arcToRelative(5f, 5f, 0f, false, true, 2.93f, 8.89f)
                arcTo(6f, 6f, 0f, false, true, 30f, 20f)
                verticalLineToRelative(0.5f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, -4.75f, 5.45f)
                lineToRelative(-0.17f, 0.54f)
                arcTo(5f, 5f, 0f, false, true, 20.31f, 30f)
                horizontalLineTo(20f)
                arcToRelative(4.97f, 4.97f, 0f, false, true, -3f, -1f)
                verticalLineTo(2.82f)
                arcTo(4.6f, 4.6f, 0f, false, true, 19.63f, 2f)
                close()
            }
        }.build()
        return _Brain32!!
    }

@Suppress("ObjectPropertyName")
private var _Brain32: ImageVector? = null
