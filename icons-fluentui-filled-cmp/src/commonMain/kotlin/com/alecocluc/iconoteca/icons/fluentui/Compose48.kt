package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Compose48: ImageVector
    get() {
        if (_Compose48 != null) {
            return _Compose48!!
        }
        _Compose48 = ImageVector.Builder(
            name = "Compose48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(26.5f, 8f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 0f, 3f)
                horizontalLineToRelative(-14f)
                arcTo(3.5f, 3.5f, 0f, false, false, 9f, 14.5f)
                verticalLineToRelative(21f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, 3.5f)
                horizontalLineToRelative(21f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 3.5f, -3.5f)
                verticalLineToRelative(-14f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, 3f, 0f)
                verticalLineToRelative(14f)
                arcToRelative(6.5f, 6.5f, 0f, false, true, -6.5f, 6.5f)
                horizontalLineToRelative(-21f)
                arcTo(6.5f, 6.5f, 0f, false, true, 6f, 35.5f)
                verticalLineToRelative(-21f)
                arcTo(6.5f, 6.5f, 0f, false, true, 12.5f, 8f)
                horizontalLineToRelative(14f)
                close()
                moveToRelative(12.94f, -1.56f)
                arcToRelative(1.5f, 1.5f, 0f, true, true, 2.12f, 2.12f)
                lineTo(22.18f, 27.94f)
                lineTo(19f, 29f)
                lineToRelative(1.06f, -3.18f)
                lineTo(39.44f, 6.44f)
                close()
            }
        }.build()
        return _Compose48!!
    }

@Suppress("ObjectPropertyName")
private var _Compose48: ImageVector? = null
