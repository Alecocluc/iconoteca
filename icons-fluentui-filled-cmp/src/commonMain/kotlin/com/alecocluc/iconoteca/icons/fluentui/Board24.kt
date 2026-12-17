package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Board24: ImageVector
    get() {
        if (_Board24 != null) {
            return _Board24!!
        }
        _Board24 = ImageVector.Builder(
            name = "Board24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(11.5f, 21f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(8.5f)
                verticalLineTo(21f)
                close()
                moveToRelative(9.5f, -3.25f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(13f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(8f)
                verticalLineToRelative(1.75f)
                close()
                moveTo(17.75f, 3f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(8.25f)
                horizontalLineToRelative(-8f)
                verticalLineTo(3f)
                horizontalLineToRelative(4.75f)
                close()
                moveTo(11.5f, 8f)
                horizontalLineTo(3f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(5.25f)
                verticalLineToRelative(5f)
                close()
            }
        }.build()
        return _Board24!!
    }

@Suppress("ObjectPropertyName")
private var _Board24: ImageVector? = null
