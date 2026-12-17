package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Person632: ImageVector
    get() {
        if (_Person632 != null) {
            return _Person632!!
        }
        _Person632 = ImageVector.Builder(
            name = "Person632",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 16f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, -14f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, 14f)
                close()
                moveToRelative(0f, -2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, -10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, 10f)
                close()
                moveToRelative(-8.5f, 6f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.47f, 0.94f, 2.95f, 2.76f, 4.1f)
                curveToRelative(1.8f, 1.16f, 4.36f, 1.9f, 7.24f, 1.9f)
                curveToRelative(0.95f, 0f, 1.87f, -0.08f, 2.74f, -0.23f)
                curveToRelative(0.2f, 0.67f, 0.49f, 1.3f, 0.87f, 1.87f)
                curveToRelative(-1.14f, 0.23f, -2.36f, 0.36f, -3.61f, 0.36f)
                curveToRelative(-3.2f, 0f, -6.14f, -0.82f, -8.32f, -2.2f)
                curveTo(5.52f, 26.41f, 4f, 24.4f, 4f, 22f)
                verticalLineToRelative(-0.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 7.5f, 18f)
                horizontalLineToRelative(11.83f)
                arcToRelative(6.7f, 6.7f, 0f, false, false, -0.72f, 2f)
                horizontalLineTo(7.5f)
                close()
                moveToRelative(17.74f, -2f)
                arcTo(3.24f, 3.24f, 0f, false, false, 22f, 21.24f)
                verticalLineTo(22f)
                arcToRelative(5f, 5f, 0f, true, true, -2f, 4f)
                verticalLineToRelative(-4.76f)
                arcToRelative(5.24f, 5.24f, 0f, false, true, 8.95f, -3.7f)
                lineToRelative(0.26f, 0.25f)
                arcToRelative(1f, 1f, 0f, false, true, -1.42f, 1.42f)
                lineToRelative(-0.25f, -0.26f)
                curveToRelative(-0.61f, -0.6f, -1.44f, -0.95f, -2.3f, -0.95f)
                close()
                moveTo(25f, 29f)
                arcToRelative(3f, 3f, 0f, true, false, 0f, -6f)
                arcToRelative(3f, 3f, 0f, false, false, 0f, 6f)
                close()
            }
        }.build()
        return _Person632!!
    }

@Suppress("ObjectPropertyName")
private var _Person632: ImageVector? = null
