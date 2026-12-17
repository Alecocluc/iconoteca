package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.RemixAdd24: ImageVector
    get() {
        if (_RemixAdd24 != null) {
            return _RemixAdd24!!
        }
        _RemixAdd24 = ImageVector.Builder(
            name = "RemixAdd24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2f, 3f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                horizontalLineToRelative(9f)
                arcToRelative(10f, 10f, 0f, false, true, 7.14f, 17f)
                horizontalLineToRelative(-3.26f)
                arcTo(8f, 8f, 0f, false, false, 12f, 4f)
                horizontalLineTo(3f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, -1f)
                close()
                moveToRelative(8.18f, 18.84f)
                curveToRelative(0.6f, 0.1f, 1.2f, 0.16f, 1.82f, 0.16f)
                horizontalLineToRelative(9f)
                arcToRelative(1f, 1f, 0f, true, false, 0f, -2f)
                horizontalLineToRelative(-9f)
                arcTo(8f, 8f, 0f, false, true, 8.12f, 5f)
                horizontalLineTo(4.86f)
                arcToRelative(10f, 10f, 0f, false, false, 5.32f, 16.83f)
                close()
                moveTo(12f, 8f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(2f)
                horizontalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, 2f)
                horizontalLineToRelative(-2f)
                verticalLineToRelative(2f)
                arcToRelative(1f, 1f, 0f, true, true, -2f, 0f)
                verticalLineToRelative(-2f)
                horizontalLineTo(9f)
                arcToRelative(1f, 1f, 0f, true, true, 0f, -2f)
                horizontalLineToRelative(2f)
                verticalLineTo(9f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, -1f)
                close()
            }
        }.build()
        return _RemixAdd24!!
    }

@Suppress("ObjectPropertyName")
private var _RemixAdd24: ImageVector? = null
