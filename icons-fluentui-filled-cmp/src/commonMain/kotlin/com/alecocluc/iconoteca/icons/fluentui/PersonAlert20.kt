package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonAlert20: ImageVector
    get() {
        if (_PersonAlert20 != null) {
            return _PersonAlert20!!
        }
        _PersonAlert20 = ImageVector.Builder(
            name = "PersonAlert20",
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
                curveToRelative(0.38f, 0f, 0.75f, -0.02f, 1.11f, -0.05f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -0.58f, -2.6f)
                lineToRelative(0.97f, -0.81f)
                verticalLineTo(13f)
                curveToRelative(0f, -0.73f, 0.2f, -1.41f, 0.53f, -2f)
                horizontalLineTo(4.01f)
                close()
                moveToRelative(7.5f, 2f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                verticalLineToRelative(2f)
                lineToRelative(1.32f, 1.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.32f, 0.88f)
                horizontalLineToRelative(-8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.32f, -0.88f)
                lineTo(11.5f, 15f)
                verticalLineToRelative(-2f)
                close()
                moveToRelative(3f, 6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.42f, -1f)
                horizontalLineToRelative(2.83f)
                curveToRelative(-0.2f, 0.58f, -0.76f, 1f, -1.41f, 1f)
                close()
            }
        }.build()
        return _PersonAlert20!!
    }

@Suppress("ObjectPropertyName")
private var _PersonAlert20: ImageVector? = null
