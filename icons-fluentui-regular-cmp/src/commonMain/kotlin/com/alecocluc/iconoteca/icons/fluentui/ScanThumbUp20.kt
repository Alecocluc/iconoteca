package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ScanThumbUp20: ImageVector
    get() {
        if (_ScanThumbUp20 != null) {
            return _ScanThumbUp20!!
        }
        _ScanThumbUp20 = ImageVector.Builder(
            name = "ScanThumbUp20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 3f)
                curveTo(3.67f, 3f, 3f, 3.67f, 3f, 4.5f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4.5f, 2f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(0f, 14f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 15.5f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(2f)
                arcTo(2.5f, 2.5f, 0f, false, false, 4.5f, 18f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-2f)
                close()
                moveTo(17f, 4.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2f)
                arcTo(2.5f, 2.5f, 0f, false, true, 18f, 4.5f)
                verticalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-2f)
                close()
                moveTo(15.5f, 17f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(2f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -1f)
                horizontalLineToRelative(2f)
                close()
                moveTo(9.52f, 5.4f)
                curveToRelative(0.2f, -0.47f, 0.8f, -1.08f, 1.63f, -0.85f)
                curveToRelative(0.54f, 0.14f, 0.92f, 0.46f, 1.13f, 0.9f)
                curveToRelative(0.19f, 0.39f, 0.22f, 0.81f, 0.23f, 1.15f)
                curveToRelative(0f, 0.36f, -0.06f, 0.76f, -0.14f, 1.1f)
                horizontalLineToRelative(0.28f)
                curveToRelative(1.2f, 0f, 2.13f, 1.13f, 1.77f, 2.3f)
                lineToRelative(-0.92f, 3f)
                arcToRelative(2.2f, 2.2f, 0f, false, true, -2.74f, 1.4f)
                lineToRelative(-3.6f, -1.08f)
                arcToRelative(1.82f, 1.82f, 0f, false, true, -1.19f, -1.07f)
                lineToRelative(-0.35f, -0.89f)
                curveToRelative(-0.32f, -0.83f, 0.03f, -1.74f, 0.8f, -2.18f)
                lineToRelative(1.24f, -0.7f)
                lineToRelative(0.03f, -0.02f)
                curveToRelative(0.04f, -0.04f, 0.12f, -0.1f, 0.22f, -0.21f)
                curveToRelative(0.2f, -0.22f, 0.5f, -0.6f, 0.79f, -1.2f)
                lineToRelative(0.36f, -0.71f)
                curveToRelative(0.18f, -0.33f, 0.3f, -0.58f, 0.46f, -0.94f)
                close()
                moveTo(8.15f, 9.35f)
                lineToRelative(-1.24f, 0.7f)
                curveToRelative(-0.36f, 0.2f, -0.5f, 0.6f, -0.36f, 0.94f)
                lineToRelative(0.35f, 0.9f)
                curveToRelative(0.09f, 0.22f, 0.28f, 0.4f, 0.54f, 0.47f)
                lineToRelative(3.6f, 1.09f)
                arcToRelative(1.2f, 1.2f, 0f, false, false, 1.5f, -0.75f)
                lineToRelative(0.93f, -3f)
                curveToRelative(0.14f, -0.46f, -0.22f, -1f, -0.82f, -1f)
                horizontalLineToRelative(-0.93f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.48f, -0.64f)
                lineToRelative(0.12f, -0.45f)
                curveToRelative(0.09f, -0.35f, 0.15f, -0.71f, 0.15f, -0.99f)
                curveToRelative(0f, -0.3f, -0.04f, -0.55f, -0.13f, -0.73f)
                arcToRelative(0.69f, 0.69f, 0f, false, false, -0.48f, -0.38f)
                arcToRelative(0.3f, 0.3f, 0f, false, false, -0.26f, 0.04f)
                arcToRelative(0.53f, 0.53f, 0f, false, false, -0.2f, 0.23f)
                curveToRelative(-0.17f, 0.4f, -0.32f, 0.7f, -0.49f, 1.02f)
                lineToRelative(-0.35f, 0.7f)
                arcToRelative(5.97f, 5.97f, 0f, false, true, -1.28f, 1.73f)
                lineToRelative(-0.1f, 0.08f)
                horizontalLineTo(8.2f)
                lineToRelative(-0.01f, 0.01f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.05f, 0.03f)
                close()
            }
        }.build()
        return _ScanThumbUp20!!
    }

@Suppress("ObjectPropertyName")
private var _ScanThumbUp20: ImageVector? = null
