package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonHome32: ImageVector
    get() {
        if (_PersonHome32 != null) {
            return _PersonHome32!!
        }
        _PersonHome32 = ImageVector.Builder(
            name = "PersonHome32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.37f, 16.1f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 3.26f, 0f)
                lineToRelative(5f, 4.28f)
                curveToRelative(0.55f, 0.48f, 0.87f, 1.17f, 0.87f, 1.9f)
                verticalLineTo(29f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                verticalLineToRelative(-3.5f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-2f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineTo(29f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-2f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.5f, -1.5f)
                verticalLineToRelative(-6.72f)
                curveToRelative(0f, -0.73f, 0.32f, -1.42f, 0.87f, -1.9f)
                lineToRelative(5f, -4.28f)
                close()
                moveToRelative(-5.97f, 3.15f)
                arcToRelative(4f, 4f, 0f, false, false, -0.68f, 0.75f)
                horizontalLineTo(7.5f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 1.47f, 0.94f, 2.95f, 2.76f, 4.1f)
                curveToRelative(1.37f, 0.88f, 3.19f, 1.52f, 5.24f, 1.78f)
                verticalLineTo(29f)
                curveToRelative(0f, 0.31f, 0.06f, 0.62f, 0.16f, 0.9f)
                curveToRelative(-2.48f, -0.24f, -4.73f, -1f, -6.48f, -2.1f)
                curveTo(5.52f, 26.41f, 4f, 24.4f, 4f, 22f)
                verticalLineToRelative(-0.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 7.5f, 18f)
                horizontalLineToRelative(9.35f)
                lineToRelative(-1.45f, 1.25f)
                close()
                moveTo(16f, 2f)
                arcToRelative(7f, 7f, 0f, true, true, 0f, 14f)
                arcToRelative(7f, 7f, 0f, false, true, 0f, -14f)
                close()
                moveToRelative(0f, 2f)
                arcToRelative(5f, 5f, 0f, true, false, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, false, 0f, -10f)
                close()
            }
        }.build()
        return _PersonHome32!!
    }

@Suppress("ObjectPropertyName")
private var _PersonHome32: ImageVector? = null
