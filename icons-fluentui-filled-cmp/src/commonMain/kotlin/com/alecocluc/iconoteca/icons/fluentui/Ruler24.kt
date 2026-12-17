package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Ruler24: ImageVector
    get() {
        if (_Ruler24 != null) {
            return _Ruler24!!
        }
        _Ruler24 = ImageVector.Builder(
            name = "Ruler24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(7f, 4.25f)
                curveTo(7f, 3.01f, 8f, 2f, 9.25f, 2f)
                horizontalLineToRelative(5.5f)
                curveTo(15.99f, 2f, 17f, 3f, 17f, 4.25f)
                verticalLineToRelative(15.5f)
                curveToRelative(0f, 1.24f, -1f, 2.25f, -2.25f, 2.25f)
                horizontalLineToRelative(-5.5f)
                arcTo(2.26f, 2.26f, 0f, false, true, 7f, 19.75f)
                verticalLineTo(4.25f)
                close()
                moveTo(8.5f, 5f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(8.5f)
                close()
                moveToRelative(0f, 3f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(8.5f)
                close()
                moveToRelative(0f, 3.25f)
                verticalLineToRelative(1.5f)
                horizontalLineToRelative(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(8.5f)
                close()
                moveToRelative(0f, 3.25f)
                verticalLineTo(16f)
                horizontalLineToRelative(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(8.5f)
                close()
                moveToRelative(0f, 3f)
                verticalLineTo(19f)
                horizontalLineToRelative(1.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(8.5f)
                close()
            }
        }.build()
        return _Ruler24!!
    }

@Suppress("ObjectPropertyName")
private var _Ruler24: ImageVector? = null
