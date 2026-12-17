package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Board24: ImageVector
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
                moveTo(17.75f, 3f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineToRelative(11.5f)
                curveToRelative(0f, 1.8f, -1.46f, 3.25f, -3.25f, 3.25f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                close()
                moveTo(4.5f, 17.75f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(5.25f)
                verticalLineToRelative(-10f)
                horizontalLineToRelative(-7f)
                verticalLineToRelative(8.25f)
                close()
                moveTo(13f, 16f)
                verticalLineToRelative(3.5f)
                horizontalLineToRelative(4.75f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(16f)
                horizontalLineTo(13f)
                close()
                moveToRelative(0f, -1.5f)
                horizontalLineToRelative(6.5f)
                verticalLineTo(6.25f)
                curveToRelative(0f, -0.97f, -0.78f, -1.75f, -1.75f, -1.75f)
                horizontalLineTo(13f)
                verticalLineToRelative(10f)
                close()
                moveToRelative(-6.75f, -10f)
                curveToRelative(-0.97f, 0f, -1.75f, 0.78f, -1.75f, 1.75f)
                verticalLineTo(8f)
                horizontalLineToRelative(7f)
                verticalLineTo(4.5f)
                horizontalLineTo(6.25f)
                close()
            }
        }.build()
        return _Board24!!
    }

@Suppress("ObjectPropertyName")
private var _Board24: ImageVector? = null
