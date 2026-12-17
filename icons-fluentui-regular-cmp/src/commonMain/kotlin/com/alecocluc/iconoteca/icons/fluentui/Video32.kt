package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Video32: ImageVector
    get() {
        if (_Video32 != null) {
            return _Video32!!
        }
        _Video32 = ImageVector.Builder(
            name = "Video32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.5f, 6f)
                arcTo(4.5f, 4.5f, 0f, false, false, 2f, 10.5f)
                verticalLineToRelative(11f)
                arcTo(4.5f, 4.5f, 0f, false, false, 6.5f, 26f)
                horizontalLineToRelative(11f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 4.5f, -4.5f)
                verticalLineToRelative(-0.49f)
                lineToRelative(4.47f, 3.09f)
                arcTo(2.25f, 2.25f, 0f, false, false, 30f, 22.25f)
                verticalLineTo(9.75f)
                arcToRelative(2.25f, 2.25f, 0f, false, false, -3.53f, -1.85f)
                lineTo(22f, 11f)
                verticalLineToRelative(-0.49f)
                arcTo(4.5f, 4.5f, 0f, false, false, 17.5f, 6f)
                horizontalLineToRelative(-11f)
                close()
                moveTo(22f, 13.42f)
                lineToRelative(5.6f, -3.87f)
                curveToRelative(0.17f, -0.12f, 0.4f, 0f, 0.4f, 0.2f)
                verticalLineToRelative(12.5f)
                curveToRelative(0f, 0.2f, -0.23f, 0.32f, -0.4f, 0.2f)
                lineTo(22f, 18.58f)
                verticalLineToRelative(-5.16f)
                close()
                moveTo(4f, 10.5f)
                arcTo(2.5f, 2.5f, 0f, false, true, 6.5f, 8f)
                horizontalLineToRelative(11f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 2.5f, 2.5f)
                verticalLineToRelative(11f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.5f, 2.5f)
                horizontalLineToRelative(-11f)
                arcTo(2.5f, 2.5f, 0f, false, true, 4f, 21.5f)
                verticalLineToRelative(-11f)
                close()
            }
        }.build()
        return _Video32!!
    }

@Suppress("ObjectPropertyName")
private var _Video32: ImageVector? = null
