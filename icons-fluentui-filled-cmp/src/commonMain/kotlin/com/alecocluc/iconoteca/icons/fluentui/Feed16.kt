package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Feed16: ImageVector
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
                moveTo(2f, 4.5f)
                curveTo(2f, 3.67f, 2.67f, 3f, 3.5f, 3f)
                horizontalLineToRelative(4f)
                curveTo(8.31f, 3f, 9f, 3.67f, 9f, 4.5f)
                verticalLineTo(5f)
                horizontalLineToRelative(3.55f)
                curveToRelative(0.73f, 0.03f, 1.45f, 0.55f, 1.45f, 1.5f)
                verticalLineToRelative(3.04f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-1.39f)
                lineToRelative(-0.14f, 0.75f)
                arcToRelative(1.44f, 1.44f, 0f, false, true, -1.47f, 1.2f)
                lineToRelative(-6f, 0.01f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 11.5f)
                verticalLineToRelative(-7f)
                close()
                moveToRelative(7f, 7f)
                curveToRelative(0f, 0.6f, 0.87f, 0.69f, 0.99f, 0.1f)
                lineTo(10.88f, 7f)
                lineToRelative(0.15f, -0.78f)
                verticalLineTo(6.2f)
                lineToRelative(0.01f, -0.06f)
                lineToRelative(0.02f, -0.04f)
                curveToRelative(0f, -0.03f, 0.01f, -0.07f, 0.03f, -0.1f)
                horizontalLineToRelative(-2.1f)
                verticalLineToRelative(5.5f)
                close()
                moveTo(4.47f, 5.99f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveToRelative(0.01f, 1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineToRelative(-2f)
                close()
                moveToRelative(0f, 2.51f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                horizontalLineToRelative(2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.26f, -0.93f)
                horizontalLineToRelative(-0.02f)
                arcTo(0.5f, 0.5f, 0f, false, false, 6.6f, 10f)
                horizontalLineTo(6.5f)
                lineTo(6.48f, 10f)
                horizontalLineTo(4.5f)
                close()
            }
        }.build()
        return _Feed16!!
    }

@Suppress("ObjectPropertyName")
private var _Feed16: ImageVector? = null
