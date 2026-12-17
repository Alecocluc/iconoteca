package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.DocumentHeaderFooter28: ImageVector
    get() {
        if (_DocumentHeaderFooter28 != null) {
            return _DocumentHeaderFooter28!!
        }
        _DocumentHeaderFooter28 = ImageVector.Builder(
            name = "DocumentHeaderFooter28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(21.25f, 2f)
                arcTo(2.75f, 2.75f, 0f, false, true, 24f, 4.75f)
                verticalLineToRelative(18.5f)
                arcTo(2.75f, 2.75f, 0f, false, true, 21.25f, 26f)
                horizontalLineTo(6.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 4f, 23.25f)
                verticalLineTo(4.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 6.75f, 2f)
                horizontalLineToRelative(14.5f)
                close()
                moveTo(9f, 19f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, 3f)
                horizontalLineToRelative(10f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineTo(9f)
                close()
                moveTo(9f, 6f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                horizontalLineToRelative(10f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                horizontalLineTo(9f)
                close()
            }
        }.build()
        return _DocumentHeaderFooter28!!
    }

@Suppress("ObjectPropertyName")
private var _DocumentHeaderFooter28: ImageVector? = null
