package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Cookies16: ImageVector
    get() {
        if (_Cookies16 != null) {
            return _Cookies16!!
        }
        _Cookies16 = ImageVector.Builder(
            name = "Cookies16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 8f)
                arcToRelative(7f, 7f, 0f, false, true, 8.02f, -6.93f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.34f, 0.79f)
                arcToRelative(2f, 2f, 0f, false, false, 1.27f, 3.11f)
                curveToRelative(0.2f, 0.03f, 0.37f, 0.2f, 0.4f, 0.4f)
                arcToRelative(2f, 2f, 0f, false, false, 3.11f, 1.27f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.79f, 0.34f)
                arcTo(7f, 7f, 0f, true, true, 1f, 8f)
                close()
                moveToRelative(7f, -6f)
                arcToRelative(6f, 6f, 0f, true, false, 6f, 5.83f)
                arcToRelative(3f, 3f, 0f, false, true, -3.87f, -1.96f)
                arcTo(3f, 3f, 0f, false, true, 8.17f, 2f)
                horizontalLineTo(8f)
                close()
                moveToRelative(0.75f, 6f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveToRelative(-3.5f, 3.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
                moveToRelative(0.25f, -5.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.5f, 0f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.5f, 0f)
                close()
                moveTo(9.75f, 12f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, 0f, -1.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                close()
            }
        }.build()
        return _Cookies16!!
    }

@Suppress("ObjectPropertyName")
private var _Cookies16: ImageVector? = null
