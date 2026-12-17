package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.CloudSwap24: ImageVector
    get() {
        if (_CloudSwap24 != null) {
            return _CloudSwap24!!
        }
        _CloudSwap24 = ImageVector.Builder(
            name = "CloudSwap24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 5.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, -4.5f, 4.29f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, 0.71f)
                horizontalLineTo(6.5f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, 6f)
                horizontalLineToRelative(2.67f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(6.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -0.42f, -8.98f)
                arcToRelative(6f, 6f, 0f, false, true, 11.84f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 3.75f, 6.18f)
                lineToRelative(-1.2f, -1.21f)
                arcToRelative(3f, 3f, 0f, false, false, -2.96f, -3.49f)
                horizontalLineToRelative(-0.27f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.74f, -0.71f)
                arcTo(4.5f, 4.5f, 0f, false, false, 12f, 5.5f)
                close()
                moveToRelative(1.78f, 9.78f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, -1.06f)
                lineToRelative(-2.5f, 2.5f)
                curveToRelative(-0.3f, 0.3f, -0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(2.5f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, -1.06f)
                lineTo(12.56f, 18f)
                horizontalLineToRelative(6.88f)
                lineToRelative(-1.22f, 1.22f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 1.06f, 1.06f)
                lineToRelative(2.5f, -2.5f)
                curveToRelative(0.3f, -0.3f, 0.3f, -0.77f, 0f, -1.06f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineToRelative(1.22f, 1.22f)
                horizontalLineToRelative(-6.88f)
                lineToRelative(1.22f, -1.22f)
                close()
            }
        }.build()
        return _CloudSwap24!!
    }

@Suppress("ObjectPropertyName")
private var _CloudSwap24: ImageVector? = null
