package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonAlert32: ImageVector
    get() {
        if (_PersonAlert32 != null) {
            return _PersonAlert32!!
        }
        _PersonAlert32 = ImageVector.Builder(
            name = "PersonAlert32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 16f)
                arcToRelative(7f, 7f, 0f, true, false, 0f, -14f)
                arcToRelative(7f, 7f, 0f, false, false, 0f, 14f)
                close()
                moveToRelative(-8.5f, 2f)
                arcTo(3.5f, 3.5f, 0f, false, false, 3f, 21.5f)
                verticalLineToRelative(0.5f)
                curveToRelative(0f, 2.4f, 1.52f, 4.42f, 3.68f, 5.8f)
                arcTo(15.67f, 15.67f, 0f, false, false, 15f, 30f)
                curveToRelative(1.7f, 0f, 3.31f, -0.23f, 4.78f, -0.65f)
                arcToRelative(3.64f, 3.64f, 0f, false, true, -0.02f, -0.25f)
                lineToRelative(-0.01f, -0.1f)
                horizontalLineTo(16.6f)
                arcToRelative(2.25f, 2.25f, 0f, false, true, -1.53f, -3.74f)
                lineTo(17f, 23.09f)
                verticalLineTo(21f)
                curveToRelative(0f, -1.08f, 0.26f, -2.1f, 0.73f, -3f)
                horizontalLineTo(6.5f)
                close()
                moveToRelative(17f, -2f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, 5f)
                verticalLineToRelative(2.66f)
                lineToRelative(-2.3f, 2.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.5f, 1.24f)
                horizontalLineToRelative(13.6f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0.5f, -1.25f)
                lineToRelative(-2.3f, -2.6f)
                verticalLineTo(21f)
                arcToRelative(5f, 5f, 0f, false, false, -5f, -5f)
                close()
                moveToRelative(0f, 15f)
                arcToRelative(2.2f, 2.2f, 0f, false, true, -2.24f, -2f)
                horizontalLineToRelative(4.49f)
                arcToRelative(2.2f, 2.2f, 0f, false, true, -2.25f, 2f)
                close()
            }
        }.build()
        return _PersonAlert32!!
    }

@Suppress("ObjectPropertyName")
private var _PersonAlert32: ImageVector? = null
