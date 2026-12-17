package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TextBold24: ImageVector
    get() {
        if (_TextBold24 != null) {
            return _TextBold24!!
        }
        _TextBold24 = ImageVector.Builder(
            name = "TextBold24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6f, 5.75f)
                curveTo(6f, 4.78f, 6.78f, 4f, 7.75f, 4f)
                horizontalLineToRelative(4.75f)
                arcToRelative(4.76f, 4.76f, 0f, false, true, 3.95f, 7.38f)
                arcTo(4.84f, 4.84f, 0f, false, true, 18f, 15f)
                curveToRelative(0f, 3.13f, -2.68f, 5f, -5f, 5f)
                horizontalLineTo(7.75f)
                curveTo(6.78f, 20f, 6f, 19.22f, 6f, 18.25f)
                verticalLineTo(5.75f)
                close()
                moveToRelative(3.5f, 7.75f)
                verticalLineToRelative(3f)
                horizontalLineTo(13f)
                curveToRelative(0.31f, 0f, 0.71f, -0.14f, 1.02f, -0.42f)
                curveToRelative(0.3f, -0.26f, 0.48f, -0.62f, 0.48f, -1.08f)
                curveToRelative(0f, -0.89f, -0.75f, -1.5f, -1.5f, -1.5f)
                horizontalLineTo(9.5f)
                close()
                moveToRelative(0f, -3.5f)
                horizontalLineToRelative(3f)
                curveToRelative(0.71f, 0f, 1.25f, -0.6f, 1.25f, -1.25f)
                curveToRelative(0f, -0.66f, -0.54f, -1.25f, -1.25f, -1.25f)
                horizontalLineToRelative(-3f)
                verticalLineTo(10f)
                close()
            }
        }.build()
        return _TextBold24!!
    }

@Suppress("ObjectPropertyName")
private var _TextBold24: ImageVector? = null
