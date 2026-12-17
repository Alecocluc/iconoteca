package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.ZoomFit16: ImageVector
    get() {
        if (_ZoomFit16 != null) {
            return _ZoomFit16!!
        }
        _ZoomFit16 = ImageVector.Builder(
            name = "ZoomFit16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.66f, 2.64f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.69f, 0.72f)
                lineToRelative(1.3f, -1.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.7f, 0f)
                lineToRelative(1.3f, 1.25f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.7f, -0.72f)
                lineToRelative(-1.3f, -1.25f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -2.08f, 0f)
                lineTo(5.66f, 2.63f)
                close()
                moveToRelative(-2.3f, 3.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.72f, -0.69f)
                lineTo(1.39f, 6.96f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 2.08f)
                lineToRelative(1.25f, 1.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.72f, -0.69f)
                lineToRelative(-1.25f, -1.3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, -0.7f)
                lineToRelative(1.25f, -1.3f)
                close()
                moveToRelative(2.99f, 6.3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, 0.72f)
                lineToRelative(1.32f, 1.26f)
                curveToRelative(0.58f, 0.55f, 1.5f, 0.55f, 2.08f, 0f)
                lineToRelative(1.3f, -1.26f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.7f, -0.72f)
                lineToRelative(-1.3f, 1.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.69f, 0f)
                lineToRelative(-1.31f, -1.25f)
                close()
                moveToRelative(7.01f, -6.99f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, -0.72f, 0.7f)
                lineToRelative(1.26f, 1.3f)
                curveToRelative(0.18f, 0.2f, 0.18f, 0.5f, 0f, 0.7f)
                lineToRelative(-1.26f, 1.3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0.72f, 0.7f)
                lineToRelative(1.26f, -1.3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -2.09f)
                lineToRelative(-1.26f, -1.3f)
                close()
                moveTo(6.5f, 5f)
                curveTo(5.67f, 5f, 5f, 5.67f, 5f, 6.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-3f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(6f, 6.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-3f)
                close()
            }
        }.build()
        return _ZoomFit16!!
    }

@Suppress("ObjectPropertyName")
private var _ZoomFit16: ImageVector? = null
