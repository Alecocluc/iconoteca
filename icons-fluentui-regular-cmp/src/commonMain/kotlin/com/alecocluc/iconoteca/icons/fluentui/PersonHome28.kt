package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonHome28: ImageVector
    get() {
        if (_PersonHome28 != null) {
            return _PersonHome28!!
        }
        _PersonHome28 = ImageVector.Builder(
            name = "PersonHome28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.2f, 14.48f)
                arcToRelative(2f, 2f, 0f, false, true, 2.6f, 0f)
                lineToRelative(4.5f, 3.86f)
                arcToRelative(2f, 2f, 0f, false, true, 0.7f, 1.51f)
                verticalLineToRelative(5.65f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineTo(24f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-1f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                verticalLineToRelative(-5.65f)
                arcToRelative(2f, 2f, 0f, false, true, 0.7f, -1.51f)
                lineToRelative(4.5f, -3.86f)
                close()
                moveToRelative(-5.06f, 3.02f)
                horizontalLineTo(7f)
                curveToRelative(-0.78f, 0f, -1.42f, 0.6f, -1.5f, 1.36f)
                verticalLineToRelative(0.85f)
                curveToRelative(0f, 2.5f, 2.95f, 4.5f, 7.5f, 4.76f)
                verticalLineToRelative(1.03f)
                curveToRelative(0f, 0.16f, 0.02f, 0.32f, 0.05f, 0.47f)
                curveTo(7.75f, 25.71f, 4f, 23.23f, 4f, 19.71f)
                verticalLineTo(19f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(8.89f)
                lineToRelative(-1.75f, 1.5f)
                close()
                moveTo(14f, 2f)
                arcToRelative(6f, 6f, 0f, true, true, 0f, 12f)
                arcToRelative(6f, 6f, 0f, false, true, 0f, -12f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, 9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, -9f)
                close()
            }
        }.build()
        return _PersonHome28!!
    }

@Suppress("ObjectPropertyName")
private var _PersonHome28: ImageVector? = null
