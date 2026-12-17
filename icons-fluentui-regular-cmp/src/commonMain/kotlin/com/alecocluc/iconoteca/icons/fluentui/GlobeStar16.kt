package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.GlobeStar16: ImageVector
    get() {
        if (_GlobeStar16 != null) {
            return _GlobeStar16!!
        }
        _GlobeStar16 = ImageVector.Builder(
            name = "GlobeStar16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 13.66f)
                arcTo(6f, 6f, 0f, true, true, 13.66f, 6f)
                arcToRelative(5.47f, 5.47f, 0f, false, false, -6.32f, 0f)
                horizontalLineTo(6.18f)
                curveToRelative(-0.08f, 0.41f, -0.13f, 0.85f, -0.16f, 1.3f)
                arcToRelative(5.47f, 5.47f, 0f, false, false, -0.93f, 2.2f)
                arcTo(12.33f, 12.33f, 0f, false, true, 5.16f, 6f)
                horizontalLineTo(3.42f)
                arcToRelative(4.98f, 4.98f, 0f, false, false, 0f, 4f)
                horizontalLineToRelative(1.6f)
                arcToRelative(5.57f, 5.57f, 0f, false, false, 0f, 1f)
                horizontalLineTo(4f)
                curveToRelative(0.35f, 0.46f, 0.78f, 0.87f, 1.26f, 1.19f)
                curveToRelative(0.17f, 0.53f, 0.42f, 1.02f, 0.74f, 1.47f)
                close()
                moveTo(9.3f, 4.32f)
                curveTo(8.88f, 3.36f, 8.37f, 3f, 8f, 3f)
                curveToRelative(-0.37f, 0f, -0.88f, 0.36f, -1.31f, 1.32f)
                curveToRelative(-0.1f, 0.2f, -0.18f, 0.43f, -0.26f, 0.68f)
                horizontalLineToRelative(3.14f)
                arcToRelative(6.19f, 6.19f, 0f, false, false, -0.26f, -0.68f)
                close()
                moveTo(5.38f, 5f)
                arcToRelative(7.53f, 7.53f, 0f, false, true, 0.66f, -1.6f)
                curveTo(5.23f, 3.75f, 4.52f, 4.3f, 4f, 5f)
                horizontalLineToRelative(1.38f)
                close()
                moveTo(12f, 5f)
                arcToRelative(5.02f, 5.02f, 0f, false, false, -2.04f, -1.6f)
                curveToRelative(0.1f, 0.16f, 0.18f, 0.33f, 0.26f, 0.5f)
                curveToRelative(0.15f, 0.34f, 0.29f, 0.7f, 0.4f, 1.1f)
                horizontalLineTo(12f)
                close()
                moveToRelative(-1.5f, 10f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveToRelative(0.95f, -5.6f)
                horizontalLineTo(13f)
                curveToRelative(0.48f, 0f, 0.69f, 0.64f, 0.3f, 0.94f)
                lineToRelative(-1.26f, 0.94f)
                lineToRelative(0.48f, 1.53f)
                curveToRelative(0.15f, 0.49f, -0.38f, 0.89f, -0.77f, 0.59f)
                lineToRelative(-1.25f, -0.95f)
                lineToRelative(-1.25f, 0.95f)
                curveToRelative(-0.4f, 0.3f, -0.92f, -0.1f, -0.77f, -0.59f)
                lineToRelative(0.48f, -1.53f)
                lineToRelative(-1.25f, -0.94f)
                curveToRelative(-0.4f, -0.3f, -0.2f, -0.95f, 0.3f, -0.95f)
                horizontalLineToRelative(1.54f)
                lineToRelative(0.47f, -1.53f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.96f, 0f)
                lineToRelative(0.47f, 1.53f)
                close()
            }
        }.build()
        return _GlobeStar16!!
    }

@Suppress("ObjectPropertyName")
private var _GlobeStar16: ImageVector? = null
