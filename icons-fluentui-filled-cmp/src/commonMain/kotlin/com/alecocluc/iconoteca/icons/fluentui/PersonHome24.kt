package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonHome24: ImageVector
    get() {
        if (_PersonHome24 != null) {
            return _PersonHome24!!
        }
        _PersonHome24 = ImageVector.Builder(
            name = "PersonHome24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16.52f, 12.36f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 1.96f, 0f)
                lineToRelative(4f, 3.43f)
                curveToRelative(0.33f, 0.28f, 0.52f, 0.7f, 0.52f, 1.14f)
                verticalLineTo(22f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineToRelative(-1.67f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-3f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, -1f)
                horizontalLineToRelative(-1.66f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(13f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                verticalLineToRelative(-5.07f)
                curveToRelative(0f, -0.44f, 0.2f, -0.86f, 0.52f, -1.14f)
                lineToRelative(4f, -3.43f)
                close()
                moveToRelative(-4.65f, 2.67f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -0.87f, 1.9f)
                verticalLineToRelative(5.03f)
                curveToRelative(-2.92f, -0.19f, -5.1f, -1.25f, -6.49f, -3.2f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -0.5f, -1.6f)
                verticalLineToRelative(-0.91f)
                curveTo(4f, 15f, 5f, 14f, 6.24f, 14f)
                horizontalLineToRelative(6.82f)
                lineToRelative(-1.2f, 1.03f)
                close()
                moveTo(12f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
            }
        }.build()
        return _PersonHome24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonHome24: ImageVector? = null
