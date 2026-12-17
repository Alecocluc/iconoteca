package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.AddSubtractCircle28: ImageVector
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
                moveTo(15.2f, 18.05f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineToRelative(-4.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                close()
                moveTo(10.99f, 7.7f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.5f, 0f)
                verticalLineToRelative(1.8f)
                horizontalLineTo(7.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineTo(9.5f)
                verticalLineToRelative(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.5f, 0f)
                verticalLineTo(11f)
                horizontalLineToRelative(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineToRelative(-1.76f)
                verticalLineTo(7.7f)
                close()
                moveTo(14f, 26f)
                arcToRelative(12f, 12f, 0f, true, true, 0f, -24f)
                arcToRelative(12f, 12f, 0f, false, true, 0f, 24f)
                close()
                moveToRelative(0f, -1.5f)
                arcToRelative(10.5f, 10.5f, 0f, false, false, 7.94f, -17.38f)
                lineTo(7.12f, 21.94f)
                arcTo(10.46f, 10.46f, 0f, false, false, 14f, 24.5f)
                close()
                moveToRelative(-7.94f, -3.62f)
                lineTo(20.88f, 6.06f)
                arcTo(10.5f, 10.5f, 0f, false, false, 6.07f, 20.87f)
                close()
            }
        }.build()
        return _AddSubtractCircle28!!
    }

@Suppress("ObjectPropertyName")
private var _AddSubtractCircle28: ImageVector? = null
