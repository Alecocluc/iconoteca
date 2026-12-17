package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DocumentSearch32: ImageVector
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
                moveTo(5f, 5f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(10.17f)
                arcToRelative(3f, 3f, 0f, false, true, 2.12f, 0.88f)
                lineToRelative(5.83f, 5.83f)
                arcToRelative(3f, 3f, 0f, false, true, 0.88f, 2.12f)
                verticalLineTo(27f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineToRelative(-6.05f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -0.45f, -2f)
                horizontalLineTo(24f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, -1f)
                verticalLineTo(12f)
                horizontalLineToRelative(-5f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(4f)
                horizontalLineTo(8f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(9.57f)
                curveToRelative(-0.7f, 0.09f, -1.37f, 0.28f, -2f, 0.55f)
                verticalLineTo(5f)
                close()
                moveToRelative(15f, 5f)
                horizontalLineToRelative(4.59f)
                lineTo(19f, 4.41f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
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
