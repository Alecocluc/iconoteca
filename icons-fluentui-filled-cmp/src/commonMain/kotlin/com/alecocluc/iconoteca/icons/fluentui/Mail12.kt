package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Mail12: ImageVector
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
                moveTo(2f, 5.25f)
                verticalLineTo(7.5f)
                curveTo(2f, 8.33f, 2.67f, 9f, 3.5f, 9f)
                horizontalLineToRelative(5f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineTo(5.25f)
                lineToRelative(-3.8f, 1.7f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.4f, 0f)
                lineTo(2f, 5.26f)
                close()
                moveToRelative(0.04f, -1.08f)
                lineTo(6f, 5.95f)
                lineToRelative(3.96f, -1.78f)
                arcTo(1.5f, 1.5f, 0f, false, false, 8.5f, 3f)
                horizontalLineToRelative(-5f)
                curveToRelative(-0.71f, 0f, -1.31f, 0.5f, -1.46f, 1.17f)
                close()
            }
        }.build()
        return _Mail12!!
    }

@Suppress("ObjectPropertyName")
private var _Mail12: ImageVector? = null
