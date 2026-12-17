package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TableStackBelow24: ImageVector
    get() {
        if (_TableStackBelow24 != null) {
            return _TableStackBelow24!!
        }
        _TableStackBelow24 = ImageVector.Builder(
            name = "TableStackBelow24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 9.5f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(5f)
                verticalLineToRelative(-5f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(8f, 9.5f)
                verticalLineToRelative(5f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -0.75f, -0.75f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(5f)
                close()
                moveTo(9.5f, 8f)
                horizontalLineToRelative(5f)
                verticalLineTo(3f)
                horizontalLineToRelative(-5f)
                verticalLineToRelative(5f)
                close()
                moveTo(16f, 9.5f)
                verticalLineToRelative(5f)
                horizontalLineToRelative(4.25f)
                curveToRelative(0.41f, 0f, 0.75f, -0.34f, 0.75f, -0.75f)
                verticalLineTo(9.5f)
                horizontalLineToRelative(-5f)
                close()
                moveTo(21f, 8f)
                horizontalLineToRelative(-5f)
                verticalLineTo(3f)
                horizontalLineToRelative(1.75f)
                curveTo(19.55f, 3f, 21f, 4.46f, 21f, 6.25f)
                verticalLineTo(8f)
                close()
                moveTo(8f, 8f)
                horizontalLineTo(3f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineTo(8f)
                verticalLineToRelative(5f)
                close()
                moveTo(3.75f, 19.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.5f)
                horizontalLineToRelative(16.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.5f)
                horizontalLineTo(3.75f)
                close()
            }
        }.build()
        return _TableStackBelow24!!
    }

@Suppress("ObjectPropertyName")
private var _TableStackBelow24: ImageVector? = null
