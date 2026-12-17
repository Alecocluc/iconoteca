package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Fax20: ImageVector
    get() {
        if (_Fax20 != null) {
            return _Fax20!!
        }
        _Fax20 = ImageVector.Builder(
            name = "Fax20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5f, 4.5f)
                curveTo(5f, 3.67f, 5.67f, 3f, 6.5f, 3f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, 0.67f, 1.5f, 1.5f)
                verticalLineTo(7f)
                horizontalLineToRelative(-1f)
                verticalLineTo(4.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, -0.5f)
                horizontalLineToRelative(-7f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(8f)
                horizontalLineToRelative(5.5f)
                curveToRelative(-0.31f, 0.42f, -0.5f, 0.94f, -0.5f, 1.5f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.56f, 0.19f, 1.08f, 0.5f, 1.5f)
                horizontalLineToRelative(-7f)
                arcTo(1.5f, 1.5f, 0f, false, true, 3f, 15.5f)
                verticalLineTo(10f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                verticalLineTo(4.5f)
                close()
                moveToRelative(1.25f, 6.13f)
                arcToRelative(0.62f, 0.62f, 0f, true, false, -1.25f, 0f)
                arcToRelative(0.62f, 0.62f, 0f, false, false, 1.25f, 0f)
                close()
                moveToRelative(0f, 2.24f)
                arcToRelative(0.62f, 0.62f, 0f, true, false, -1.25f, 0f)
                arcToRelative(0.62f, 0.62f, 0f, false, false, 1.25f, 0f)
                close()
                moveToRelative(1.63f, -0.5f)
                arcToRelative(0.62f, 0.62f, 0f, true, false, 0f, 1.25f)
                arcToRelative(0.62f, 0.62f, 0f, false, false, 0f, -1.24f)
                close()
                moveToRelative(0.62f, -1.74f)
                arcToRelative(0.62f, 0.62f, 0f, true, false, -1.25f, 0f)
                arcToRelative(0.62f, 0.62f, 0f, false, false, 1.25f, 0f)
                close()
                moveToRelative(5f, -2.63f)
                curveToRelative(-0.83f, 0f, -1.5f, 0.67f, -1.5f, 1.5f)
                verticalLineToRelative(6f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(2f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-6f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-2f)
                close()
            }
        }.build()
        return _Fax20!!
    }

@Suppress("ObjectPropertyName")
private var _Fax20: ImageVector? = null
