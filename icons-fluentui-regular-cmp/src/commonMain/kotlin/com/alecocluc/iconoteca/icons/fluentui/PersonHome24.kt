package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonHome24: ImageVector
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
                curveToRelative(-0.16f, 0.14f, -0.3f, 0.3f, -0.42f, 0.47f)
                horizontalLineToRelative(-5.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(0.58f)
                curveToRelative(0f, 0.53f, 0.2f, 1.05f, 0.54f, 1.46f)
                curveToRelative(1.1f, 1.28f, 2.74f, 2.01f, 4.96f, 2.17f)
                verticalLineToRelative(1.5f)
                curveToRelative(-2.66f, -0.17f, -4.7f, -1.06f, -6.1f, -2.7f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -0.9f, -2.43f)
                verticalLineToRelative(-0.58f)
                curveTo(4f, 15f, 5.01f, 14f, 6.25f, 14f)
                horizontalLineToRelative(6.82f)
                lineToRelative(-1.2f, 1.03f)
                close()
                moveTo(12f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
            }
        }.build()
        return _PersonHome24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonHome24: ImageVector? = null
