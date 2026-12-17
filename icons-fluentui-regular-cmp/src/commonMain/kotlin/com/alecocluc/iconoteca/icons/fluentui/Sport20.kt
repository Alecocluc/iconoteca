package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Sport20: ImageVector
    get() {
        if (_Sport20 != null) {
            return _Sport20!!
        }
        _Sport20 = ImageVector.Builder(
            name = "Sport20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.7f, 12.7f)
                arcToRelative(5f, 5f, 0f, false, false, 1.46f, -0.83f)
                lineTo(8.13f, 4.84f)
                arcTo(5f, 5f, 0f, false, false, 7.3f, 6.3f)
                arcToRelative(8.95f, 8.95f, 0f, false, false, -1f, -0.2f)
                arcToRelative(6f, 6f, 0f, true, true, 7.6f, 7.6f)
                arcToRelative(8.97f, 8.97f, 0f, false, false, -0.2f, -1f)
                close()
                moveToRelative(-1f, -4.7f)
                lineToRelative(3.17f, 3.16f)
                arcToRelative(4.98f, 4.98f, 0f, false, false, 1.06f, -4.02f)
                arcToRelative(2.99f, 2.99f, 0f, false, true, -3.17f, -0.2f)
                lineTo(12.71f, 8f)
                close()
                moveToRelative(3.17f, -3.16f)
                lineToRelative(-1.39f, 1.38f)
                arcToRelative(2f, 2f, 0f, false, false, 2.16f, -0.08f)
                arcToRelative(5f, 5f, 0f, false, false, -0.77f, -1.3f)
                close()
                moveTo(12.5f, 4.5f)
                curveToRelative(0f, -0.52f, 0.13f, -1f, 0.36f, -1.43f)
                arcToRelative(5.03f, 5.03f, 0f, false, false, -4.02f, 1.06f)
                lineTo(12f, 7.29f)
                lineToRelative(1.05f, -1.05f)
                arcToRelative(2.99f, 2.99f, 0f, false, true, -0.55f, -1.74f)
                close()
                moveToRelative(1f, 0f)
                curveToRelative(0f, 0.37f, 0.1f, 0.72f, 0.28f, 1.02f)
                lineToRelative(1.38f, -1.4f)
                arcToRelative(5f, 5f, 0f, false, false, -1.3f, -0.76f)
                arcToRelative(2f, 2f, 0f, false, false, -0.36f, 1.14f)
                close()
                moveTo(3.5f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(10f)
                arcToRelative(7f, 7f, 0f, false, false, 7f, 7f)
                horizontalLineToRelative(1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                verticalLineTo(15f)
                arcToRelative(7f, 7f, 0f, false, false, -7f, -7f)
                horizontalLineTo(3.5f)
                close()
                moveTo(2f, 8.5f)
                curveTo(2f, 7.67f, 2.67f, 7f, 3.5f, 7f)
                horizontalLineTo(5f)
                arcToRelative(8f, 8f, 0f, false, true, 8f, 8f)
                verticalLineToRelative(1.5f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(10f)
                arcToRelative(8f, 8f, 0f, false, true, -8f, -8f)
                verticalLineTo(8.5f)
                close()
                moveToRelative(4.15f, 2.65f)
                curveToRelative(0.2f, -0.2f, 0.5f, -0.2f, 0.7f, 0f)
                lineToRelative(2f, 2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.7f, 0.7f)
                lineToRelative(-2f, -2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                close()
            }
        }.build()
        return _Sport20!!
    }

@Suppress("ObjectPropertyName")
private var _Sport20: ImageVector? = null
