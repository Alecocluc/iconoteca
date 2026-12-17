package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PlayMultiple16: ImageVector
    get() {
        if (_PlayMultiple16 != null) {
            return _PlayMultiple16!!
        }
        _PlayMultiple16 = ImageVector.Builder(
            name = "PlayMultiple16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.44f, 12.56f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.8f, 0.24f)
                lineToRelative(8f, -4.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.6f)
                lineTo(6.21f, 1.18f)
                arcTo(1.52f, 1.52f, 0f, false, false, 4f, 2.5f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.4f, 0.16f, 0.78f, 0.44f, 1.06f)
                close()
                moveToRelative(0.7f, -10.41f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.6f, -0.09f)
                lineToRelative(8f, 4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 0.87f)
                lineToRelative(-7.99f, 4.5f)
                arcTo(0.5f, 0.5f, 0f, false, true, 5f, 11.5f)
                verticalLineToRelative(-9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.15f, -0.35f)
                close()
                moveToRelative(6.62f, 8.69f)
                lineToRelative(1.22f, -0.68f)
                lineToRelative(0.02f, 0.25f)
                arcToRelative(1.51f, 1.51f, 0f, false, true, -0.76f, 1.31f)
                lineToRelative(-5.08f, 2.86f)
                curveToRelative(-0.51f, 0.27f, -1.08f, 0.41f, -1.66f, 0.42f)
                curveToRelative(-0.3f, 0f, -0.61f, -0.04f, -0.91f, -0.13f)
                arcTo(3.46f, 3.46f, 0f, false, true, 2f, 11.5f)
                verticalLineTo(5.91f)
                arcToRelative(1.48f, 1.48f, 0f, false, true, 1f, -1.39f)
                verticalLineToRelative(6.98f)
                arcToRelative(2.51f, 2.51f, 0f, false, false, 3.7f, 2.19f)
                lineToRelative(5.05f, -2.84f)
                lineToRelative(0.01f, -0.01f)
                close()
            }
        }.build()
        return _PlayMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _PlayMultiple16: ImageVector? = null
