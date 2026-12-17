package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AddSubtractCircle48: ImageVector
    get() {
        if (_AddSubtractCircle48 != null) {
            return _AddSubtractCircle48!!
        }
        _AddSubtractCircle48 = ImageVector.Builder(
            name = "AddSubtractCircle48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(27.25f, 29.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(7.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, -2.5f)
                horizontalLineToRelative(-7.5f)
                close()
                moveTo(24f, 44f)
                arcToRelative(20f, 20f, 0f, true, false, 0f, -40f)
                arcToRelative(20f, 20f, 0f, false, false, 0f, 40f)
                close()
                moveToRelative(0f, -2.5f)
                curveToRelative(-4.38f, 0f, -8.39f, -1.61f, -11.46f, -4.27f)
                lineToRelative(24.69f, -24.69f)
                arcTo(17.5f, 17.5f, 0f, false, true, 24f, 41.5f)
                close()
                moveTo(12.25f, 17.25f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(-2.75f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                verticalLineTo(16f)
                horizontalLineToRelative(2.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineTo(19f)
                verticalLineToRelative(2.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineTo(18.5f)
                horizontalLineToRelative(-3f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
            }
        }.build()
        return _AddSubtractCircle48!!
    }

@Suppress("ObjectPropertyName")
private var _AddSubtractCircle48: ImageVector? = null
