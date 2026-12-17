package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.BookOpen24: ImageVector
    get() {
        if (_BookOpen24 != null) {
            return _BookOpen24!!
        }
        _BookOpen24 = ImageVector.Builder(
            name = "BookOpen24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(12f, 19.14f)
                curveToRelative(-0.5f, 0.53f, -1.21f, 0.86f, -2f, 0.86f)
                horizontalLineTo(3.75f)
                curveTo(2.78f, 20f, 2f, 19.22f, 2f, 18.25f)
                verticalLineTo(5.75f)
                curveTo(2f, 4.78f, 2.78f, 4f, 3.75f, 4f)
                horizontalLineTo(10f)
                curveToRelative(0.79f, 0f, 1.5f, 0.33f, 2f, 0.86f)
                curveToRelative(0.5f, -0.53f, 1.21f, -0.86f, 2f, -0.86f)
                horizontalLineToRelative(6.25f)
                curveToRelative(0.97f, 0f, 1.75f, 0.78f, 1.75f, 1.75f)
                verticalLineToRelative(12.5f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineTo(14f)
                curveToRelative(-0.79f, 0f, -1.5f, -0.33f, -2f, -0.86f)
                close()
                moveTo(3.5f, 5.75f)
                verticalLineToRelative(12.5f)
                curveToRelative(0f, 0.14f, 0.11f, 0.25f, 0.25f, 0.25f)
                horizontalLineTo(10f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(6.75f)
                curveToRelative(0f, -0.69f, -0.56f, -1.25f, -1.25f, -1.25f)
                horizontalLineTo(3.75f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, 0.25f)
                close()
                moveToRelative(9.25f, 11.5f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(6.25f)
                curveToRelative(0.14f, 0f, 0.25f, -0.11f, 0.25f, -0.25f)
                verticalLineTo(5.75f)
                arcToRelative(0.25f, 0.25f, 0f, false, false, -0.25f, -0.25f)
                horizontalLineTo(14f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(10.5f)
                close()
            }
        }.build()
        return _BookOpen24!!
    }

@Suppress("ObjectPropertyName")
private var _BookOpen24: ImageVector? = null
