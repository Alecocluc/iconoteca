package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Tag20: ImageVector
    get() {
        if (_Tag20 != null) {
            return _Tag20!!
        }
        _Tag20 = ImageVector.Builder(
            name = "Tag20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 7f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                arcToRelative(1f, 1f, 0f, false, false, 0f, 2f)
                close()
                moveToRelative(-2.87f, -5f)
                arcToRelative(2f, 2f, 0f, false, false, -1.43f, 0.58f)
                lineTo(3.02f, 9.25f)
                arcToRelative(2f, 2f, 0f, false, false, 0f, 2.83f)
                lineToRelative(4.95f, 4.95f)
                arcToRelative(2f, 2f, 0f, false, false, 2.83f, 0f)
                lineToRelative(6.63f, -6.63f)
                arcTo(2f, 2f, 0f, false, false, 18f, 8.98f)
                verticalLineTo(4.03f)
                arcToRelative(2f, 2f, 0f, false, false, -1.99f, -2f)
                lineTo(11.12f, 2f)
                close()
                moveToRelative(-0.72f, 1.3f)
                arcToRelative(1f, 1f, 0f, false, true, 0.71f, -0.3f)
                lineToRelative(4.9f, 0.03f)
                arcToRelative(1f, 1f, 0f, false, true, 0.99f, 1f)
                verticalLineToRelative(4.95f)
                arcToRelative(1f, 1f, 0f, false, true, -0.29f, 0.7f)
                lineToRelative(-6.63f, 6.64f)
                arcToRelative(1f, 1f, 0f, false, true, -1.41f, 0f)
                lineToRelative(-4.95f, -4.95f)
                arcToRelative(1f, 1f, 0f, false, true, 0f, -1.41f)
                lineToRelative(6.68f, -6.67f)
                close()
            }
        }.build()
        return _Tag20!!
    }

@Suppress("ObjectPropertyName")
private var _Tag20: ImageVector? = null
