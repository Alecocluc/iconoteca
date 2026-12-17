package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.TextUnderline20: ImageVector
    get() {
        if (_TextUnderline20 != null) {
            return _TextUnderline20!!
        }
        _TextUnderline20 = ImageVector.Builder(
            name = "TextUnderline20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(6.45f)
                arcTo(5.02f, 5.02f, 0f, false, false, 10f, 15f)
                curveToRelative(2.77f, 0f, 5f, -2.26f, 5f, -5.05f)
                verticalLineTo(3.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(6.45f)
                curveTo(14f, 12.2f, 12.2f, 14f, 10f, 14f)
                reflectiveCurveToRelative(-4f, -1.8f, -4f, -4.05f)
                verticalLineTo(3.5f)
                close()
                moveToRelative(-1f, 13f)
                curveToRelative(0f, -0.28f, 0.22f, -0.5f, 0.5f, -0.5f)
                horizontalLineToRelative(9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0f, 1f)
                horizontalLineToRelative(-9f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                close()
            }
        }.build()
        return _TextUnderline20!!
    }

@Suppress("ObjectPropertyName")
private var _TextUnderline20: ImageVector? = null
