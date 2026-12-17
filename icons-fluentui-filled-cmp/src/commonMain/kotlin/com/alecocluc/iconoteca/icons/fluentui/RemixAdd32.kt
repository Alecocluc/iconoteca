package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.RemixAdd32: ImageVector
    get() {
        if (_RemixAdd32 != null) {
            return _RemixAdd32!!
        }
        _RemixAdd32 = ImageVector.Builder(
            name = "RemixAdd32",
            defaultWidth = 32.dp,
            defaultHeight = 32.dp,
            viewportWidth = 32f,
            viewportHeight = 32f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 3.25f)
                curveTo(2f, 2.56f, 2.56f, 2f, 3.25f, 2f)
                horizontalLineTo(16f)
                arcToRelative(14f, 14f, 0f, false, true, 9.8f, 24f)
                horizontalLineToRelative(-4.12f)
                arcTo(11.5f, 11.5f, 0f, false, false, 16f, 4.5f)
                horizontalLineTo(3.25f)
                curveTo(2.56f, 4.5f, 2f, 3.94f, 2f, 3.25f)
                close()
                moveTo(2f, 16f)
                arcToRelative(13.94f, 13.94f, 0f, false, false, 2.04f, 7.29f)
                arcTo(14f, 14f, 0f, false, false, 16f, 30f)
                horizontalLineToRelative(11.75f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineTo(16f)
                arcTo(11.5f, 11.5f, 0f, false, true, 10.32f, 6f)
                horizontalLineTo(6.2f)
                arcTo(13.96f, 13.96f, 0f, false, false, 2f, 16f)
                close()
                moveToRelative(14f, -6f)
                curveToRelative(0.69f, 0f, 1.25f, 0.56f, 1.25f, 1.25f)
                verticalLineToRelative(3.5f)
                horizontalLineToRelative(3.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-3.5f)
                verticalLineToRelative(3.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, -2.5f, 0f)
                verticalLineToRelative(-3.5f)
                horizontalLineToRelative(-3.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, -2.5f)
                horizontalLineToRelative(3.5f)
                verticalLineToRelative(-3.5f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                close()
            }
        }.build()
        return _RemixAdd32!!
    }

@Suppress("ObjectPropertyName")
private var _RemixAdd32: ImageVector? = null
