package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.LinkMultiple16: ImageVector
    get() {
        if (_LinkMultiple16 != null) {
            return _LinkMultiple16!!
        }
        _LinkMultiple16 = ImageVector.Builder(
            name = "LinkMultiple16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(1f, 6.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 4.5f, 3f)
                horizontalLineToRelative(4f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 3.47f, 3.03f)
                arcToRelative(3.54f, 3.54f, 0f, false, true, -0.12f, 1.5f)
                arcTo(3.5f, 3.5f, 0f, false, true, 8.5f, 10f)
                horizontalLineToRelative(-0.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(0.75f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, -4f)
                horizontalLineToRelative(-4f)
                arcToRelative(2f, 2f, 0f, false, false, -1.26f, 3.55f)
                arcTo(4.5f, 4.5f, 0f, false, false, 3f, 9.66f)
                arcTo(3.5f, 3.5f, 0f, false, true, 1f, 6.5f)
                close()
                moveToRelative(8f, 0.25f)
                curveToRelative(0f, 0.41f, -0.34f, 0.75f, -0.75f, 0.75f)
                horizontalLineTo(7.5f)
                arcToRelative(2f, 2f, 0f, true, false, 0f, 4f)
                horizontalLineToRelative(4f)
                arcToRelative(2f, 2f, 0f, false, false, 1.26f, -3.55f)
                arcTo(4.5f, 4.5f, 0f, false, false, 13f, 6.34f)
                arcTo(3.5f, 3.5f, 0f, false, true, 11.5f, 13f)
                horizontalLineToRelative(-4f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, 0f, -7f)
                horizontalLineToRelative(0.75f)
                curveToRelative(0.41f, 0f, 0.75f, 0.34f, 0.75f, 0.75f)
                close()
            }
        }.build()
        return _LinkMultiple16!!
    }

@Suppress("ObjectPropertyName")
private var _LinkMultiple16: ImageVector? = null
