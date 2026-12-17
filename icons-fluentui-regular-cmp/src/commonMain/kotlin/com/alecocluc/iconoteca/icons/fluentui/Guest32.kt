package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Guest32: ImageVector
    get() {
        if (_Guest32 != null) {
            return _Guest32!!
        }
        _Guest32 = ImageVector.Builder(
            name = "Guest32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 10f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(-2f, 4f)
                arcToRelative(2f, 2f, 0f, true, true, 4f, 0f)
                arcToRelative(2f, 2f, 0f, false, true, -4f, 0f)
                close()
                moveToRelative(-4.5f, 7.6f)
                arcToRelative(2.6f, 2.6f, 0f, false, true, 2.6f, -2.6f)
                horizontalLineToRelative(7.8f)
                arcToRelative(2.6f, 2.6f, 0f, false, true, 2.6f, 2.6f)
                curveToRelative(0f, 1.55f, -0.84f, 2.7f, -2.07f, 3.41f)
                arcTo(8.97f, 8.97f, 0f, false, true, 16f, 26f)
                curveToRelative(-1.67f, 0f, -3.24f, -0.3f, -4.43f, -0.99f)
                arcTo(3.86f, 3.86f, 0f, false, true, 9.5f, 21.6f)
                close()
                moveToRelative(2.6f, -0.6f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, -0.6f, 0.6f)
                curveToRelative(0f, 0.7f, 0.34f, 1.26f, 1.07f, 1.68f)
                curveToRelative(0.78f, 0.45f, 1.96f, 0.72f, 3.43f, 0.72f)
                curveToRelative(1.47f, 0f, 2.65f, -0.27f, 3.43f, -0.72f)
                curveToRelative(0.73f, -0.42f, 1.07f, -0.97f, 1.07f, -1.69f)
                arcToRelative(0.6f, 0.6f, 0f, false, false, -0.6f, -0.59f)
                horizontalLineToRelative(-7.8f)
                close()
                moveTo(14f, 6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(4f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-4f)
                close()
                moveToRelative(9.5f, -4f)
                arcTo(3.5f, 3.5f, 0f, false, true, 27f, 5.5f)
                verticalLineToRelative(21f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, -3.5f, 3.5f)
                horizontalLineToRelative(-15f)
                arcTo(3.5f, 3.5f, 0f, false, true, 5f, 26.5f)
                verticalLineToRelative(-21f)
                arcTo(3.5f, 3.5f, 0f, false, true, 8.5f, 2f)
                horizontalLineToRelative(15f)
                close()
                moveTo(7f, 5.5f)
                verticalLineToRelative(21f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(15f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-21f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-15f)
                curveTo(7.67f, 4f, 7f, 4.67f, 7f, 5.5f)
                close()
            }
        }.build()
        return _Guest32!!
    }

@Suppress("ObjectPropertyName")
private var _Guest32: ImageVector? = null
