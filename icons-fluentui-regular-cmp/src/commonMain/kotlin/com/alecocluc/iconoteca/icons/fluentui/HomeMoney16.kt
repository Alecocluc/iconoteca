package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.HomeMoney16: ImageVector
    get() {
        if (_HomeMoney16 != null) {
            return _HomeMoney16!!
        }
        _HomeMoney16 = ImageVector.Builder(
            name = "HomeMoney16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 9f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineToRelative(3f)
                curveToRelative(0f, 0.83f, -0.67f, 1.5f, -1.5f, 1.5f)
                horizontalLineToRelative(-6f)
                arcTo(1.5f, 1.5f, 0f, false, true, 6f, 13.5f)
                verticalLineToRelative(-3f)
                curveTo(6f, 9.67f, 6.67f, 9f, 7.5f, 9f)
                horizontalLineToRelative(6f)
                close()
                moveTo(7.31f, 1.26f)
                arcToRelative(1f, 1f, 0f, false, true, 1.38f, 0f)
                lineToRelative(4.84f, 4.58f)
                curveToRelative(0.3f, 0.28f, 0.47f, 0.68f, 0.47f, 1.1f)
                verticalLineToRelative(1.11f)
                arcToRelative(2.51f, 2.51f, 0f, false, false, -0.5f, -0.05f)
                horizontalLineTo(13f)
                verticalLineTo(6.93f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.16f, -0.36f)
                lineTo(8f, 1.99f)
                lineTo(3.16f, 6.57f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.16f, 0.36f)
                verticalLineToRelative(5.57f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineTo(5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 0.17f, 0.02f, 0.34f, 0.05f, 0.5f)
                horizontalLineTo(3.5f)
                arcTo(1.5f, 1.5f, 0f, false, true, 2f, 12.5f)
                verticalLineTo(6.93f)
                curveToRelative(0f, -0.41f, 0.17f, -0.8f, 0.47f, -1.09f)
                lineToRelative(4.84f, -4.58f)
                close()
                moveTo(7f, 13.5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                horizontalLineToRelative(1f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                verticalLineToRelative(1f)
                close()
                moveToRelative(7f, -1f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                horizontalLineToRelative(1f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(-3.5f, -2f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                close()
                moveToRelative(-3f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                verticalLineToRelative(1f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                horizontalLineToRelative(-1f)
                close()
                moveToRelative(5f, 0f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                verticalLineToRelative(-1f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                horizontalLineToRelative(-1f)
                close()
            }
        }.build()
        return _HomeMoney16!!
    }

@Suppress("ObjectPropertyName")
private var _HomeMoney16: ImageVector? = null
