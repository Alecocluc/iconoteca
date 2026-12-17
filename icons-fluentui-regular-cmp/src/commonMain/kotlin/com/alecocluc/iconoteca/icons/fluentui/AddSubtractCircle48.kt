package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AddSubtractCircle48: ImageVector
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
                moveTo(26f, 30.75f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(7.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-7.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
                moveToRelative(-7f, -17.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, -2.5f, 0f)
                verticalLineTo(16f)
                horizontalLineToRelative(-3f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(3f)
                verticalLineToRelative(2.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 2.5f, 0f)
                verticalLineTo(18.5f)
                horizontalLineToRelative(2.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(19f)
                verticalLineToRelative(-2.75f)
                close()
                moveTo(24f, 44f)
                arcToRelative(20f, 20f, 0f, true, true, 0f, -40f)
                arcToRelative(20f, 20f, 0f, false, true, 0f, 40f)
                close()
                moveToRelative(0f, -2.5f)
                arcToRelative(17.5f, 17.5f, 0f, false, false, 13.23f, -28.96f)
                lineTo(12.54f, 37.23f)
                arcTo(17.43f, 17.43f, 0f, false, false, 24f, 41.5f)
                close()
                moveToRelative(-13.23f, -6.04f)
                lineToRelative(24.69f, -24.69f)
                arcToRelative(17.5f, 17.5f, 0f, false, false, -24.69f, 24.69f)
                close()
            }
        }.build()
        return _AddSubtractCircle48!!
    }

@Suppress("ObjectPropertyName")
private var _AddSubtractCircle48: ImageVector? = null
