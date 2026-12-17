package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.StackStar24: ImageVector
    get() {
        if (_StackStar24 != null) {
            return _StackStar24!!
        }
        _StackStar24 = ImageVector.Builder(
            name = "StackStar24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4f, 4f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 1.1f, 0.9f, 2f, 2f, 2f)
                horizontalLineToRelative(11f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineTo(6f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, -2f)
                horizontalLineTo(4f)
                close()
                moveToRelative(5.5f, 2.1f)
                curveToRelative(0.19f, 0f, 0.36f, 0.1f, 0.45f, 0.28f)
                lineToRelative(0.88f, 1.76f)
                lineToRelative(1.73f, 0.21f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.26f, 0.88f)
                lineToRelative(-1.27f, 1.06f)
                lineToRelative(0.44f, 1.95f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.76f, 0.53f)
                lineTo(9.5f, 11.7f)
                lineToRelative(-1.74f, 1.08f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.75f, -0.53f)
                lineToRelative(0.44f, -1.95f)
                lineToRelative(-1.27f, -1.06f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.26f, -0.88f)
                lineToRelative(1.73f, -0.21f)
                lineToRelative(0.88f, -1.76f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.45f, -0.28f)
                close()
                moveToRelative(-3f, 11.4f)
                arcTo(2f, 2f, 0f, false, true, 4.56f, 16f)
                horizontalLineTo(15.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2.5f, -2.5f)
                verticalLineTo(6.56f)
                arcToRelative(2f, 2f, 0f, false, true, 1.5f, 1.94f)
                verticalLineToRelative(5f)
                arcToRelative(4f, 4f, 0f, false, true, -4f, 4f)
                horizontalLineToRelative(-9f)
                close()
                moveTo(9f, 20f)
                arcToRelative(2f, 2f, 0f, false, true, -1.94f, -1.5f)
                horizontalLineToRelative(9.19f)
                curveToRelative(2.35f, 0f, 4.25f, -1.9f, 4.25f, -4.25f)
                verticalLineTo(9.06f)
                arcTo(2f, 2f, 0f, false, true, 22f, 11f)
                verticalLineToRelative(3.25f)
                arcTo(5.75f, 5.75f, 0f, false, true, 16.25f, 20f)
                horizontalLineTo(9f)
                close()
            }
        }.build()
        return _StackStar24!!
    }

@Suppress("ObjectPropertyName")
private var _StackStar24: ImageVector? = null
