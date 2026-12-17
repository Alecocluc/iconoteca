package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonInfo20: ImageVector
    get() {
        if (_PersonInfo20 != null) {
            return _PersonInfo20!!
        }
        _PersonInfo20 = ImageVector.Builder(
            name = "PersonInfo20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9f, 2f)
                arcToRelative(4f, 4f, 0f, true, false, 0f, 8f)
                arcToRelative(4f, 4f, 0f, false, false, 0f, -8f)
                close()
                moveToRelative(-5f, 9f)
                arcToRelative(2f, 2f, 0f, false, false, -2f, 2f)
                curveToRelative(0f, 1.7f, 0.83f, 2.97f, 2.13f, 3.8f)
                arcTo(9.14f, 9.14f, 0f, false, false, 9f, 18f)
                curveToRelative(0.41f, 0f, 0.82f, -0.02f, 1.21f, -0.06f)
                arcToRelative(5.48f, 5.48f, 0f, false, true, 0.05f, -6.94f)
                horizontalLineTo(4f)
                close()
                moveToRelative(9.88f, 1.5f)
                arcToRelative(0.62f, 0.62f, 0f, true, true, 1.24f, 0f)
                arcToRelative(0.62f, 0.62f, 0f, false, true, -1.24f, 0f)
                close()
                moveToRelative(1.12f, 4f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -1f, 0f)
                verticalLineToRelative(-2f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 1f, 0f)
                verticalLineToRelative(2f)
                close()
                moveToRelative(-5f, -2f)
                arcToRelative(4.5f, 4.5f, 0f, true, true, 9f, 0f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -9f, 0f)
                close()
                moveToRelative(1f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -7f, 0f)
                close()
            }
        }.build()
        return _PersonInfo20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonInfo20: ImageVector? = null
