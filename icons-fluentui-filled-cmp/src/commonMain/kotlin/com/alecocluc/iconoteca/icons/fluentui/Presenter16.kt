package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Presenter16: ImageVector
    get() {
        if (_Presenter16 != null) {
            return _Presenter16!!
        }
        _Presenter16 = ImageVector.Builder(
            name = "Presenter16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(13.5f, 8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.35f, 0.85f)
                lineTo(11f, 11.71f)
                verticalLineToRelative(1.54f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-2.5f)
                curveTo(5.78f, 15f, 5f, 14.22f, 5f, 13.25f)
                verticalLineToRelative(-1.54f)
                lineTo(2.15f, 8.85f)
                arcTo(0.5f, 0.5f, 0f, false, true, 2.5f, 8f)
                horizontalLineToRelative(11f)
                close()
                moveTo(9.75f, 6f)
                curveToRelative(0.7f, 0f, 1.3f, 0.4f, 1.58f, 1f)
                horizontalLineTo(4.67f)
                curveToRelative(0.28f, -0.6f, 0.88f, -1f, 1.58f, -1f)
                horizontalLineToRelative(3.5f)
                close()
                moveTo(8f, 1f)
                arcToRelative(2f, 2f, 0f, true, true, 0f, 4f)
                arcToRelative(2f, 2f, 0f, false, true, 0f, -4f)
                close()
            }
        }.build()
        return _Presenter16!!
    }

@Suppress("ObjectPropertyName")
private var _Presenter16: ImageVector? = null
