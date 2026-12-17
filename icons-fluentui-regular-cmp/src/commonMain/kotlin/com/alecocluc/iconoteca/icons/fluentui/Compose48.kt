package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Compose48: ImageVector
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
                moveTo(26.75f, 8f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-14.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, -3.75f, 3.75f)
                verticalLineToRelative(21.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, 3.75f)
                horizontalLineToRelative(21.5f)
                arcToRelative(3.75f, 3.75f, 0f, false, false, 3.75f, -3.75f)
                verticalLineToRelative(-14.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, 2.5f, 0f)
                verticalLineToRelative(14.5f)
                curveTo(40f, 39.2f, 37.2f, 42f, 33.75f, 42f)
                horizontalLineToRelative(-21.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 6f, 35.75f)
                verticalLineToRelative(-21.5f)
                curveTo(6f, 10.8f, 8.8f, 8f, 12.25f, 8f)
                horizontalLineToRelative(14.5f)
                close()
                moveToRelative(13.12f, -1.63f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 1.76f, 1.76f)
                lineTo(21.65f, 28.12f)
                lineTo(19f, 29f)
                lineToRelative(0.88f, -2.65f)
                lineTo(39.87f, 6.37f)
                close()
            }
        }.build()
        return _Compose48!!
    }

@Suppress("ObjectPropertyName")
private var _Compose48: ImageVector? = null
