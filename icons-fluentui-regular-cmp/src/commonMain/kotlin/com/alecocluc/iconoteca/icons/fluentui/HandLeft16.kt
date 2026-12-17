package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HandLeft16: ImageVector
    get() {
        if (_HandLeft16 != null) {
            return _HandLeft16!!
        }
        _HandLeft16 = ImageVector.Builder(
            name = "HandLeft16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8.5f, 2f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, 1f, 0f)
                verticalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 1f, 0f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.57f, -0.25f, 1.3f, -0.63f, 2.04f)
                curveToRelative(-0.38f, 0.73f, -0.84f, 1.43f, -1.2f, 1.92f)
                curveToRelative(-0.25f, 0.34f, -0.66f, 0.54f, -1.1f, 0.54f)
                horizontalLineTo(8.22f)
                curveToRelative(-0.72f, 0f, -1.4f, -0.56f, -1.74f, -1.36f)
                arcToRelative(10.95f, 10.95f, 0f, false, false, -2.28f, -3.3f)
                curveToRelative(-0.39f, -0.4f, -0.74f, -0.7f, -1f, -0.91f)
                verticalLineToRelative(-0.01f)
                curveToRelative(0.1f, -0.12f, 0.2f, -0.2f, 0.3f, -0.24f)
                arcToRelative(0.7f, 0.7f, 0f, false, true, 0.45f, -0.09f)
                curveToRelative(0.34f, 0.05f, 0.74f, 0.32f, 1.19f, 0.76f)
                arcTo(0.5f, 0.5f, 0f, false, false, 6f, 8.5f)
                verticalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 1f, 0f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                close()
                moveTo(12f, 4.09f)
                verticalLineTo(3.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.05f, -1.4f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.9f, 0f)
                arcTo(1.5f, 1.5f, 0f, false, false, 5f, 3.5f)
                verticalLineToRelative(3.95f)
                curveToRelative(-0.28f, -0.17f, -0.58f, -0.3f, -0.9f, -0.35f)
                arcToRelative(1.7f, 1.7f, 0f, false, false, -1.08f, 0.2f)
                curveToRelative(-0.35f, 0.2f, -0.66f, 0.5f, -0.94f, 0.92f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.13f, 0.69f)
                lineToRelative(0.02f, 0.01f)
                arcToRelative(5.33f, 5.33f, 0f, false, true, 0.35f, 0.28f)
                curveToRelative(0.23f, 0.2f, 0.56f, 0.48f, 0.91f, 0.84f)
                arcToRelative(9.95f, 9.95f, 0f, false, true, 2.08f, 2.99f)
                curveTo(6f, 14.06f, 6.97f, 15f, 8.23f, 15f)
                horizontalLineToRelative(1.83f)
                curveToRelative(0.74f, 0f, 1.46f, -0.33f, 1.91f, -0.95f)
                curveToRelative(0.38f, -0.52f, 0.88f, -1.26f, 1.29f, -2.06f)
                curveToRelative(0.4f, -0.78f, 0.74f, -1.68f, 0.74f, -2.49f)
                verticalLineToRelative(-4f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2f, -1.41f)
                close()
                moveToRelative(0f, 3.41f)
                close()
            }
        }.build()
        return _HandLeft16!!
    }

@Suppress("ObjectPropertyName")
private var _HandLeft16: ImageVector? = null
