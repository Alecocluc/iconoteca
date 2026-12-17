package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.WindowNewRotate18032: ImageVector
    get() {
        if (_WindowNewRotate18032 != null) {
            return _WindowNewRotate18032!!
        }
        _WindowNewRotate18032 = ImageVector.Builder(
            name = "WindowNewRotate18032",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7.5f, 29f)
                arcTo(4.5f, 4.5f, 0f, false, true, 3f, 24.5f)
                verticalLineToRelative(-13f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.03f, -4.47f)
                arcTo(4.5f, 4.5f, 0f, false, true, 11.5f, 3f)
                horizontalLineToRelative(10f)
                arcToRelative(7.5f, 7.5f, 0f, false, true, 7.5f, 7.5f)
                verticalLineToRelative(10f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, -4.02f, 4.48f)
                arcTo(4.5f, 4.5f, 0f, false, true, 20.5f, 29f)
                horizontalLineToRelative(-13f)
                close()
                moveTo(25f, 22.95f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, 2f, -2.45f)
                verticalLineToRelative(-10f)
                arcTo(5.5f, 5.5f, 0f, false, false, 21.5f, 5f)
                horizontalLineToRelative(-10f)
                arcToRelative(2.5f, 2.5f, 0f, false, false, -2.45f, 2f)
                horizontalLineTo(20.5f)
                arcToRelative(4.5f, 4.5f, 0f, false, true, 4.5f, 4.5f)
                verticalLineToRelative(11.45f)
                close()
                moveTo(17f, 24f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-5.59f)
                lineToRelative(8.3f, -8.3f)
                arcToRelative(1f, 1f, 0f, true, false, -1.42f, -1.4f)
                lineTo(10f, 20.58f)
                verticalLineTo(15f)
                arcToRelative(1f, 1f, 0f, true, false, -2f, 0f)
                verticalLineToRelative(8f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(8f)
                close()
            }
        }.build()
        return _WindowNewRotate18032!!
    }

@Suppress("ObjectPropertyName")
private var _WindowNewRotate18032: ImageVector? = null
