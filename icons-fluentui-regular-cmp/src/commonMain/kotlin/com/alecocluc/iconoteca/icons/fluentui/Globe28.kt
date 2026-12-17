package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Globe28: ImageVector
    get() {
        if (_Globe28 != null) {
            return _Globe28!!
        }
        _Globe28 = ImageVector.Builder(
            name = "Globe28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 3.5f)
                curveToRelative(0.99f, 0f, 2.11f, 0.89f, 3.03f, 2.86f)
                curveToRelative(0.42f, 0.9f, 0.77f, 1.96f, 1.02f, 3.14f)
                horizontalLineToRelative(-8.1f)
                curveToRelative(0.25f, -1.18f, 0.6f, -2.25f, 1.02f, -3.14f)
                curveTo(11.89f, 4.4f, 13f, 3.5f, 14f, 3.5f)
                close()
                moveTo(9.6f, 5.73f)
                arcTo(16.5f, 16.5f, 0f, false, false, 8.43f, 9.5f)
                horizontalLineTo(4.51f)
                curveTo(5.71f, 6.97f, 7.9f, 5f, 10.57f, 4.07f)
                curveToRelative(-0.36f, 0.5f, -0.68f, 1.06f, -0.96f, 1.66f)
                close()
                moveTo(8.19f, 11f)
                arcToRelative(24.34f, 24.34f, 0f, false, false, 0f, 6f)
                horizontalLineTo(3.93f)
                arcToRelative(10.5f, 10.5f, 0f, false, true, 0f, -6f)
                horizontalLineToRelative(4.25f)
                close()
                moveToRelative(0.24f, 7.5f)
                curveToRelative(0.28f, 1.4f, 0.68f, 2.69f, 1.19f, 3.77f)
                curveToRelative(0.28f, 0.6f, 0.6f, 1.16f, 0.96f, 1.66f)
                arcToRelative(10.53f, 10.53f, 0f, false, true, -6.06f, -5.43f)
                horizontalLineToRelative(3.91f)
                close()
                moveToRelative(1.53f, 0f)
                horizontalLineToRelative(8.1f)
                arcToRelative(14.7f, 14.7f, 0f, false, true, -1.02f, 3.14f)
                curveTo(16.11f, 23.6f, 15f, 24.5f, 14f, 24.5f)
                curveToRelative(-0.99f, 0f, -2.11f, -0.89f, -3.03f, -2.86f)
                arcToRelative(14.7f, 14.7f, 0f, false, true, -1.02f, -3.14f)
                close()
                moveTo(18.3f, 17f)
                horizontalLineTo(9.7f)
                arcToRelative(22.74f, 22.74f, 0f, false, true, 0f, -6f)
                horizontalLineToRelative(8.6f)
                arcToRelative(22.74f, 22.74f, 0f, false, true, 0f, 6f)
                close()
                moveToRelative(1.28f, 1.5f)
                horizontalLineToRelative(3.91f)
                arcToRelative(10.53f, 10.53f, 0f, false, true, -6.06f, 5.43f)
                curveToRelative(0.36f, -0.5f, 0.68f, -1.06f, 0.96f, -1.66f)
                curveToRelative(0.5f, -1.08f, 0.91f, -2.36f, 1.19f, -3.77f)
                close()
                moveToRelative(4.49f, -1.5f)
                horizontalLineToRelative(-4.25f)
                arcToRelative(24.34f, 24.34f, 0f, false, false, 0f, -6f)
                horizontalLineToRelative(4.25f)
                arcToRelative(10.5f, 10.5f, 0f, false, true, 0f, 6f)
                close()
                moveTo(17.43f, 4.07f)
                curveToRelative(2.67f, 0.93f, 4.86f, 2.9f, 6.06f, 5.43f)
                horizontalLineToRelative(-3.91f)
                curveToRelative(-0.28f, -1.4f, -0.68f, -2.69f, -1.19f, -3.77f)
                curveToRelative(-0.28f, -0.6f, -0.6f, -1.16f, -0.96f, -1.66f)
                close()
                moveTo(14f, 26f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, -24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                close()
            }
        }.build()
        return _Globe28!!
    }

@Suppress("ObjectPropertyName")
private var _Globe28: ImageVector? = null
