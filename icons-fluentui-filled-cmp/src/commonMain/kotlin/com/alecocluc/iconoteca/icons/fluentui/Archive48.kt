package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Archive48: ImageVector
    get() {
        if (_Archive48 != null) {
            return _Archive48!!
        }
        _Archive48 = ImageVector.Builder(
            name = "Archive48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 17.4f)
                curveToRelative(0.32f, 0.06f, 0.66f, 0.1f, 1f, 0.1f)
                horizontalLineToRelative(30f)
                curveToRelative(0.34f, 0f, 0.68f, -0.04f, 1f, -0.1f)
                verticalLineToRelative(18.35f)
                curveTo(40f, 39.2f, 37.2f, 42f, 33.75f, 42f)
                horizontalLineToRelative(-19.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 8f, 35.75f)
                verticalLineTo(17.4f)
                close()
                moveTo(20.25f, 22f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(7.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, -2.5f)
                horizontalLineToRelative(-7.5f)
                close()
                moveTo(39f, 6f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, 3f)
                verticalLineToRelative(3.5f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, 3f)
                horizontalLineTo(9f)
                arcToRelative(3f, 3f, 0f, false, true, -3f, -3f)
                verticalLineTo(9f)
                arcToRelative(3f, 3f, 0f, false, true, 3f, -3f)
                horizontalLineToRelative(30f)
                close()
            }
        }.build()
        return _Archive48!!
    }

@Suppress("ObjectPropertyName")
private var _Archive48: ImageVector? = null
