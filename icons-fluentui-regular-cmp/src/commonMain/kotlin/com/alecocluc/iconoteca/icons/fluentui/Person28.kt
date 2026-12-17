package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Person28: ImageVector
    get() {
        if (_Person28 != null) {
            return _Person28!!
        }
        _Person28 = ImageVector.Builder(
            name = "Person28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21f, 16f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(0.71f)
                curveTo(24f, 23.3f, 19.79f, 26f, 14f, 26f)
                reflectiveCurveTo(4f, 23.43f, 4f, 19.71f)
                verticalLineTo(19f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(14f)
                close()
                moveToRelative(0f, 1.5f)
                horizontalLineTo(7f)
                curveToRelative(-0.78f, 0f, -1.42f, 0.6f, -1.5f, 1.36f)
                verticalLineToRelative(0.85f)
                curveToRelative(0f, 2.68f, 3.39f, 4.79f, 8.5f, 4.79f)
                curveToRelative(4.93f, 0f, 8.35f, -2.1f, 8.5f, -4.62f)
                verticalLineTo(19f)
                curveToRelative(0f, -0.78f, -0.6f, -1.42f, -1.36f, -1.5f)
                horizontalLineTo(21f)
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
        return _Person28!!
    }

@Suppress("ObjectPropertyName")
private var _Person28: ImageVector? = null
