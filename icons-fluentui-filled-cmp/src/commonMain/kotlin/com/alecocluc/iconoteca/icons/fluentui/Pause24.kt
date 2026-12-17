package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Pause24: ImageVector
    get() {
        if (_Pause24 != null) {
            return _Pause24!!
        }
        _Pause24 = ImageVector.Builder(
            name = "Pause24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(5.75f, 3f)
                curveTo(4.78f, 3f, 4f, 3.78f, 4f, 4.75f)
                verticalLineToRelative(14.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.96f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(4.75f)
                curveTo(11f, 3.78f, 10.2f, 3f, 9.25f, 3f)
                horizontalLineToRelative(-3.5f)
                close()
                moveToRelative(9f, 0f)
                curveTo(13.78f, 3f, 13f, 3.78f, 13f, 4.75f)
                verticalLineToRelative(14.5f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(3.5f)
                curveToRelative(0.96f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineTo(4.75f)
                curveTo(20f, 3.78f, 19.2f, 3f, 18.25f, 3f)
                horizontalLineToRelative(-3.5f)
                close()
            }
        }.build()
        return _Pause24!!
    }

@Suppress("ObjectPropertyName")
private var _Pause24: ImageVector? = null
