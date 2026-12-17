package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.AddSubtractCircle28: ImageVector
    get() {
        if (_AddSubtractCircle28 != null) {
            return _AddSubtractCircle28!!
        }
        _AddSubtractCircle28 = ImageVector.Builder(
            name = "AddSubtractCircle28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.95f, 17.3f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-4.5f)
                close()
                moveTo(14f, 26f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, -24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, 24f)
                close()
                moveToRelative(0f, -1.5f)
                curveToRelative(-2.63f, 0f, -5.03f, -0.97f, -6.88f, -2.56f)
                lineTo(21.94f, 7.12f)
                arcTo(10.5f, 10.5f, 0f, false, true, 14f, 24.5f)
                close()
                moveTo(7f, 10.25f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(1.74f)
                verticalLineTo(7.7f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, 1.5f, 0f)
                verticalLineToRelative(1.8f)
                horizontalLineToRelative(1.76f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(11f)
                verticalLineToRelative(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                verticalLineTo(11f)
                horizontalLineTo(7.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
            }
        }.build()
        return _AddSubtractCircle28!!
    }

@Suppress("ObjectPropertyName")
private var _AddSubtractCircle28: ImageVector? = null
