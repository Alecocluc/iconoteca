package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Feed16: ImageVector
    get() {
        if (_Feed16 != null) {
            return _Feed16!!
        }
        _Feed16 = ImageVector.Builder(
            name = "Feed16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(4.5f, 7.49f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1.98f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineTo(4.5f)
                close()
                moveToRelative(0f, 2.51f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(1.98f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(4.5f)
                close()
                moveToRelative(0.48f, -4.51f)
                arcToRelative(0.5f, 0.5f, 0f, true, true, -1f, 0f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                close()
                moveTo(3.5f, 3f)
                curveTo(2.67f, 3f, 2f, 3.67f, 2f, 4.5f)
                verticalLineToRelative(7f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(6f)
                curveToRelative(0.65f, 0f, 1.3f, -0.39f, 1.47f, -1.21f)
                lineToRelative(0.14f, -0.75f)
                horizontalLineToRelative(1.39f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(6.51f)
                curveToRelative(0f, -0.96f, -0.72f, -1.48f, -1.45f, -1.51f)
                horizontalLineTo(8.99f)
                verticalLineToRelative(-0.5f)
                curveTo(9f, 3.67f, 8.32f, 3f, 7.5f, 3f)
                horizontalLineTo(3.5f)
                close()
                moveTo(9f, 6f)
                horizontalLineToRelative(2.09f)
                arcToRelative(1.57f, 1.57f, 0f, false, false, -0.06f, 0.23f)
                lineToRelative(-0.15f, 0.78f)
                lineToRelative(-0.9f, 4.58f)
                curveToRelative(-0.11f, 0.6f, -0.99f, 0.51f, -0.99f, -0.1f)
                verticalLineTo(6f)
                close()
                moveToRelative(-1f, 5.5f)
                curveToRelative(0f, 0.18f, 0.02f, 0.35f, 0.07f, 0.5f)
                horizontalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-7f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(4f)
                curveToRelative(0.27f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(7f)
                close()
                moveToRelative(4.5f, -1.46f)
                horizontalLineToRelative(-1.2f)
                lineToRelative(0.56f, -2.84f)
                lineToRelative(0.15f, -0.78f)
                curveToRelative(0.11f, -0.6f, 0.99f, -0.52f, 0.99f, 0.09f)
                verticalLineToRelative(3.03f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                close()
            }
        }.build()
        return _Feed16!!
    }

@Suppress("ObjectPropertyName")
private var _Feed16: ImageVector? = null
