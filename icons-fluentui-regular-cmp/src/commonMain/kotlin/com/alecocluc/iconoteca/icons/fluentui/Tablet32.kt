package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Tablet32: ImageVector
    get() {
        if (_Tablet32 != null) {
            return _Tablet32!!
        }
        _Tablet32 = ImageVector.Builder(
            name = "Tablet32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13f, 21f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, 2f)
                horizontalLineToRelative(6f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-6f)
                close()
                moveTo(5.25f, 5f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 8.25f)
                verticalLineToRelative(15.5f)
                curveTo(2f, 25.55f, 3.46f, 27f, 5.25f, 27f)
                horizontalLineToRelative(21.5f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(8.25f)
                curveTo(30f, 6.45f, 28.54f, 5f, 26.75f, 5f)
                horizontalLineTo(5.25f)
                close()
                moveTo(4f, 8.25f)
                curveTo(4f, 7.56f, 4.56f, 7f, 5.25f, 7f)
                horizontalLineToRelative(21.5f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(15.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineTo(5.25f)
                curveTo(4.56f, 25f, 4f, 24.44f, 4f, 23.75f)
                verticalLineTo(8.25f)
                close()
            }
        }.build()
        return _Tablet32!!
    }

@Suppress("ObjectPropertyName")
private var _Tablet32: ImageVector? = null
