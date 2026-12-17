package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Feed20: ImageVector
    get() {
        if (_Feed20 != null) {
            return _Feed20!!
        }
        _Feed20 = ImageVector.Builder(
            name = "Feed20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12.47f, 17f)
                horizontalLineTo(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineTo(4.5f)
                curveTo(2f, 3.67f, 2.67f, 3f, 3.5f, 3f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(6f)
                horizontalLineToRelative(4.48f)
                curveToRelative(0.77f, 0.02f, 1.52f, 0.6f, 1.52f, 1.58f)
                verticalLineToRelative(4.92f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-2.1f)
                lineToRelative(-0.43f, 1.82f)
                curveToRelative(-0.19f, 0.82f, -0.85f, 1.2f, -1.5f, 1.18f)
                close()
                moveTo(15f, 7f)
                horizontalLineTo(12f)
                verticalLineToRelative(8.48f)
                curveToRelative(0f, 0.6f, 0.86f, 0.7f, 1f, 0.12f)
                lineToRelative(1.94f, -8.37f)
                lineToRelative(0.07f, -0.23f)
                close()
                moveTo(5.5f, 7f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, 1f)
                close()
                moveTo(5f, 10f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                close()
                moveToRelative(0f, 3.5f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineToRelative(-3f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                close()
            }
        }.build()
        return _Feed20!!
    }

@Suppress("ObjectPropertyName")
private var _Feed20: ImageVector? = null
