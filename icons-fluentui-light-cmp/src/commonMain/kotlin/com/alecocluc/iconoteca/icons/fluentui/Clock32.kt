package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Light.Clock32: ImageVector
    get() {
        if (_Clock32 != null) {
            return _Clock32!!
        }
        _Clock32 = ImageVector.Builder(
            name = "Clock32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(16f, 8.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, -1f, 0f)
                verticalLineToRelative(8f)
                curveToRelative(0f, 0.28f, 0.22f, 0.5f, 0.5f, 0.5f)
                horizontalLineToRelative(5f)
                arcToRelative(0.5f, 0.5f, 0f, false, false, 0f, -1f)
                horizontalLineTo(16f)
                verticalLineTo(8.5f)
                close()
                moveTo(30f, 16f)
                arcToRelative(14f, 14f, 0f, true, true, -28f, 0f)
                arcToRelative(14f, 14f, 0f, false, true, 28f, 0f)
                close()
                moveToRelative(-1f, 0f)
                arcToRelative(13f, 13f, 0f, true, false, -26f, 0f)
                arcToRelative(13f, 13f, 0f, false, false, 26f, 0f)
                close()
            }
        }.build()
        return _Clock32!!
    }

@Suppress("ObjectPropertyName")
private var _Clock32: ImageVector? = null
