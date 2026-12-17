package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BoardSplit24: ImageVector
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
                moveTo(3f, 6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(6.25f)
                close()
                moveToRelative(1.5f, 6.25f)
                verticalLineToRelative(5.25f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineTo(14f)
                verticalLineToRelative(-7f)
                horizontalLineTo(4.5f)
                close()
                moveTo(14f, 11f)
                verticalLineTo(4.5f)
                horizontalLineTo(6.25f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(11f)
                horizontalLineTo(14f)
                close()
                moveToRelative(5.5f, -1.5f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(4f)
                verticalLineToRelative(-5f)
                close()
                moveToRelative(0f, 6.5f)
                horizontalLineToRelative(-4f)
                verticalLineToRelative(3.5f)
                horizontalLineToRelative(2.25f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(16f)
                close()
                moveToRelative(0f, -8f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(15.5f)
                verticalLineTo(8f)
                horizontalLineToRelative(4f)
                close()
            }
        }.build()
        return _BoardSplit24!!
    }

@Suppress("ObjectPropertyName")
private var _BoardSplit24: ImageVector? = null
