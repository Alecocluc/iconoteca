package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Person632: ImageVector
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
                moveTo(23f, 9f)
                arcTo(7f, 7f, 0f, true, true, 9f, 9f)
                arcToRelative(7f, 7f, 0f, false, true, 14f, 0f)
                close()
                moveTo(4f, 21.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 7.5f, 18f)
                horizontalLineToRelative(11.83f)
                arcToRelative(6.71f, 6.71f, 0f, false, false, -0.83f, 3.24f)
                verticalLineTo(26f)
                curveToRelative(0f, 1.35f, 0.41f, 2.6f, 1.11f, 3.64f)
                curveToRelative(-1.14f, 0.23f, -2.36f, 0.36f, -3.61f, 0.36f)
                curveToRelative(-3.2f, 0f, -6.14f, -0.82f, -8.32f, -2.2f)
                curveTo(5.52f, 26.41f, 4f, 24.4f, 4f, 22f)
                verticalLineToRelative(-0.5f)
                close()
                moveTo(25.24f, 18f)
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
