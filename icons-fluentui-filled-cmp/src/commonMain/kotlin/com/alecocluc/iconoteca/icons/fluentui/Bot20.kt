package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Bot20: ImageVector
    get() {
        if (_Bot20 != null) {
            return _Bot20!!
        }
        _Bot20 = ImageVector.Builder(
            name = "Bot20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14.7f, 11.5f)
                curveToRelative(0.99f, 0f, 1.8f, 0.81f, 1.8f, 1.81f)
                verticalLineToRelative(0.7f)
                arcToRelative(3.52f, 3.52f, 0f, false, true, -1.13f, 2.55f)
                curveToRelative(-0.95f, 0.87f, -2.6f, 1.44f, -5.37f, 1.44f)
                reflectiveCurveToRelative(-4.42f, -0.57f, -5.37f, -1.44f)
                arcTo(3.52f, 3.52f, 0f, false, true, 3.5f, 14f)
                horizontalLineTo(3.5f)
                verticalLineToRelative(-0.69f)
                curveToRelative(0f, -1f, 0.81f, -1.8f, 1.8f, -1.8f)
                horizontalLineToRelative(9.4f)
                close()
                moveTo(6.5f, 3f)
                curveTo(5.67f, 3f, 5f, 3.67f, 5f, 4.5f)
                verticalLineToRelative(4f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(7f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                verticalLineToRelative(-4f)
                curveToRelative(0f, -0.83f, -0.67f, -1.5f, -1.5f, -1.5f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(-0.5f)
                curveToRelative(0f, -0.3f, -0.22f, -0.5f, -0.5f, -0.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -0.5f, 0.5f)
                verticalLineTo(3f)
                horizontalLineToRelative(-3f)
                close()
                moveTo(7f, 6.5f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                close()
                moveToRelative(4f, 0f)
                arcToRelative(1f, 1f, 0f, true, true, 2f, 0f)
                arcToRelative(1f, 1f, 0f, false, true, -2f, 0f)
                close()
            }
        }.build()
        return _Bot20!!
    }

@Suppress("ObjectPropertyName")
private var _Bot20: ImageVector? = null
