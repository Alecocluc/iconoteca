package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Stop24: ImageVector
    get() {
        if (_Stop24 != null) {
            return _Stop24!!
        }
        _Stop24 = ImageVector.Builder(
            name = "Stop24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(19.25f, 4.5f)
                curveToRelative(0.14f, 0f, 0.25f, 0.11f, 0.25f, 0.25f)
                verticalLineToRelative(14.5f)
                curveToRelative(0f, 0.14f, -0.11f, 0.25f, -0.25f, 0.25f)
                horizontalLineTo(4.75f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.25f, -0.25f)
                verticalLineTo(4.75f)
                curveToRelative(0f, -0.14f, 0.11f, -0.25f, 0.25f, -0.25f)
                horizontalLineToRelative(14.5f)
                close()
                moveTo(4.75f, 3f)
                curveTo(3.78f, 3f, 3f, 3.78f, 3f, 4.75f)
                verticalLineToRelative(14.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(14.5f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(4.75f)
                curveTo(21f, 3.78f, 20.22f, 3f, 19.25f, 3f)
                horizontalLineTo(4.75f)
                close()
            }
        }.build()
        return _Stop24!!
    }

@Suppress("ObjectPropertyName")
private var _Stop24: ImageVector? = null
