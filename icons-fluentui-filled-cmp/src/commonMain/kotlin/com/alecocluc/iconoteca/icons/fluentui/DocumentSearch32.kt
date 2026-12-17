package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentSearch32: ImageVector
    get() {
        if (_DocumentSearch32 != null) {
            return _DocumentSearch32!!
        }
        _DocumentSearch32 = ImageVector.Builder(
            name = "DocumentSearch32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(17f, 9f)
                verticalLineTo(2f)
                horizontalLineTo(8f)
                arcToRelative(3f, 3f, 0f, false, false, -3f, 3f)
                verticalLineToRelative(10.12f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 9.77f, 10.1f)
                lineToRelative(2.5f, 2.51f)
                curveToRelative(0.61f, 0.62f, 0.84f, 1.48f, 0.68f, 2.27f)
                horizontalLineTo(24f)
                arcToRelative(3f, 3f, 0f, false, false, 3f, -3f)
                verticalLineTo(12f)
                horizontalLineToRelative(-7f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                close()
                moveToRelative(2f, 0f)
                verticalLineTo(2.12f)
                arcToRelative(3f, 3f, 0f, false, true, 1.3f, 0.76f)
                lineToRelative(5.82f, 5.83f)
                arcToRelative(3f, 3f, 0f, false, true, 0.76f, 1.29f)
                horizontalLineTo(20f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveTo(8f, 28f)
                curveToRelative(1.3f, 0f, 2.5f, -0.41f, 3.48f, -1.1f)
                lineToRelative(3.31f, 3.3f)
                arcToRelative(1f, 1f, 0f, false, false, 1.42f, -1.4f)
                lineToRelative(-3.32f, -3.32f)
                arcTo(6f, 6f, 0f, true, false, 8f, 28f)
                close()
                moveToRelative(0f, -2f)
                arcToRelative(4f, 4f, 0f, true, true, 0f, -8f)
                arcToRelative(4f, 4f, 0f, false, true, 0f, 8f)
                close()
            }
        }.build()
        return _DocumentSearch32!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentSearch32: ImageVector? = null
