package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Mail12: ImageVector
    get() {
        if (_Mail12 != null) {
            return _Mail12!!
        }
        _Mail12 = ImageVector.Builder(
            name = "Mail12",
            defaultWidth = 12.dp,
            defaultHeight = 12.dp,
            viewportWidth = 12f,
            viewportHeight = 12f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3.5f, 3f)
                curveTo(2.67f, 3f, 2f, 3.67f, 2f, 4.5f)
                verticalLineToRelative(3f)
                curveTo(2f, 8.33f, 2.67f, 9f, 3.5f, 9f)
                horizontalLineToRelative(5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-3f)
                curveTo(10f, 3.67f, 9.33f, 3f, 8.5f, 3f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(3f, 4.5f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(5f)
                curveToRelative(0.28f, 0f, 0.5f, 0.22f, 0.5f, 0.5f)
                verticalLineToRelative(0.17f)
                lineTo(6f, 5.96f)
                lineTo(3f, 4.67f)
                verticalLineTo(4.5f)
                close()
                moveToRelative(0f, 1.26f)
                lineToRelative(2.8f, 1.2f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0.4f, 0f)
                lineTo(9f, 5.76f)
                verticalLineTo(7.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                horizontalLineToRelative(-5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineTo(5.76f)
                close()
            }
        }.build()
        return _Mail12!!
    }

@Suppress("ObjectPropertyName")
private var _Mail12: ImageVector? = null
