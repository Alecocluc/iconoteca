package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonNote20: ImageVector
    get() {
        if (_PersonNote20 != null) {
            return _PersonNote20!!
        }
        _PersonNote20 = ImageVector.Builder(
            name = "PersonNote20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveTo(7f, 6f)
                arcToRelative(3f, 3f, 0f, true, true, 6f, 0f)
                arcToRelative(3f, 3f, 0f, false, true, -6f, 0f)
                close()
                moveToRelative(-2f, 5f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                curveToRelative(0f, 1.7f, 0.83f, 2.97f, 2.13f, 3.8f)
                curveToRelative(1.1f, 0.69f, 2.5f, 1.07f, 4.03f, 1.17f)
                arcTo(3f, 3f, 0f, false, true, 9f, 17f)
                verticalLineToRelative(-0.04f)
                arcToRelative(7.42f, 7.42f, 0f, false, true, -3.33f, -1f)
                arcTo(3.36f, 3.36f, 0f, false, true, 4f, 13f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(4.17f)
                arcToRelative(3f, 3f, 0f, false, true, 0.6f, -1f)
                horizontalLineTo(5f)
                close()
                moveToRelative(5f, 2f)
                curveToRelative(0f, -1.1f, 0.9f, -2f, 2f, -2f)
                horizontalLineToRelative(5f)
                arcToRelative(2f, 2f, 0f, false, true, 2f, 2f)
                verticalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, 2f)
                horizontalLineToRelative(-5f)
                arcToRelative(2f, 2f, 0f, false, true, -2f, -2f)
                verticalLineToRelative(-4f)
                close()
                moveToRelative(6.5f, 3f)
                horizontalLineToRelative(-4f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                close()
                moveToRelative(-4f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, 1f)
                horizontalLineToRelative(4f)
                arcToRelative(0.5f, 0.5f, 0f, true, false, 0f, -1f)
                horizontalLineToRelative(-4f)
                close()
            }
        }.build()
        return _PersonNote20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonNote20: ImageVector? = null
