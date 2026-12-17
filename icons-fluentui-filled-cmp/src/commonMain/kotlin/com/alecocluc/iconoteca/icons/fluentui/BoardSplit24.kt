package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.BoardSplit24: ImageVector
    get() {
        if (_BoardSplit24 != null) {
            return _BoardSplit24!!
        }
        _BoardSplit24 = ImageVector.Builder(
            name = "BoardSplit24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.25f, 3f)
                arcTo(3.25f, 3.25f, 0f, false, false, 3f, 6.25f)
                verticalLineTo(11f)
                horizontalLineToRelative(11f)
                verticalLineTo(3f)
                horizontalLineTo(6.25f)
                close()
                moveTo(3f, 17.75f)
                verticalLineTo(12.5f)
                horizontalLineToRelative(11f)
                verticalLineTo(21f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                close()
                moveTo(15.5f, 16f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(2.25f)
                curveToRelative(1.8f, 0f, 3.25f, -1.46f, 3.25f, -3.25f)
                verticalLineTo(16f)
                horizontalLineToRelative(-5.5f)
                close()
                moveToRelative(5.5f, -1.5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(-5.5f)
                verticalLineToRelative(5f)
                horizontalLineTo(21f)
                close()
                moveTo(21f, 8f)
                horizontalLineToRelative(-5.5f)
                verticalLineTo(3f)
                horizontalLineToRelative(2.25f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineTo(8f)
                close()
            }
        }.build()
        return _BoardSplit24!!
    }

@Suppress("ObjectPropertyName")
private var _BoardSplit24: ImageVector? = null
