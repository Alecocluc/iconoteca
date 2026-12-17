package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Cookies28: ImageVector
    get() {
        if (_Cookies28 != null) {
            return _Cookies28!!
        }
        _Cookies28 = ImageVector.Builder(
            name = "Cookies28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 14f)
                arcTo(12f, 12f, 0f, false, true, 16.19f, 2.2f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.38f, 1.28f)
                arcToRelative(3.49f, 3.49f, 0f, false, false, 1.4f, 5.87f)
                curveToRelative(0.31f, 0.1f, 0.53f, 0.38f, 0.53f, 0.7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 6.13f, 2.26f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.3f, 0.42f)
                arcTo(12f, 12f, 0f, true, true, 2f, 14f)
                close()
                moveTo(14f, 3.5f)
                arcToRelative(10.5f, 10.5f, 0f, true, false, 10.5f, 10.83f)
                arcToRelative(5f, 5f, 0f, false, true, -7.46f, -3.73f)
                arcToRelative(5f, 5f, 0f, false, true, -2.38f, -7.08f)
                lineTo(14f, 3.5f)
                close()
                moveTo(15.25f, 14f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                close()
                moveTo(9f, 20.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
                moveTo(9.25f, 11f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                close()
                moveTo(17f, 21.25f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 0f, 2.5f)
                close()
            }
        }.build()
        return _Cookies28!!
    }

@Suppress("ObjectPropertyName")
private var _Cookies28: ImageVector? = null
