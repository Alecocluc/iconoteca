package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Certificate32: ImageVector
    get() {
        if (_Certificate32 != null) {
            return _Certificate32!!
        }
        _Certificate32 = ImageVector.Builder(
            name = "Certificate32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.25f, 4f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 7.25f)
                verticalLineToRelative(7.92f)
                arcToRelative(6.99f, 6.99f, 0f, false, true, 11.5f, 7.94f)
                verticalLineTo(25f)
                horizontalLineToRelative(13.25f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(7.25f)
                curveTo(30f, 5.45f, 28.54f, 4f, 26.75f, 4f)
                horizontalLineTo(5.25f)
                close()
                moveTo(9f, 10f)
                horizontalLineToRelative(14f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                close()
                moveToRelative(7f, 8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-6f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(-3f, 1.5f)
                arcToRelative(5.5f, 5.5f, 0f, true, true, -11f, 0f)
                arcToRelative(5.5f, 5.5f, 0f, false, true, 11f, 0f)
                close()
                moveToRelative(-1f, 5.36f)
                arcToRelative(6.97f, 6.97f, 0f, false, true, -9f, 0f)
                verticalLineTo(29f)
                arcToRelative(1f, 1f, 0f, false, false, 1.53f, 0.85f)
                lineTo(7.5f, 28f)
                lineToRelative(2.97f, 1.85f)
                arcTo(1f, 1f, 0f, false, false, 12f, 29f)
                verticalLineToRelative(-4.14f)
                close()
            }
        }.build()
        return _Certificate32!!
    }

@Suppress("ObjectPropertyName")
private var _Certificate32: ImageVector? = null
