package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Note24: ImageVector
    get() {
        if (_Note24 != null) {
            return _Note24!!
        }
        _Note24 = ImageVector.Builder(
            name = "Note24",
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
                verticalLineTo(13f)
                horizontalLineToRelative(-4.75f)
                arcTo(3.25f, 3.25f, 0f, false, false, 13f, 16.25f)
                verticalLineTo(21f)
                horizontalLineTo(6.25f)
                arcTo(3.25f, 3.25f, 0f, false, true, 3f, 17.75f)
                verticalLineTo(6.25f)
                curveTo(3f, 4.45f, 4.46f, 3f, 6.25f, 3f)
                horizontalLineToRelative(11.5f)
                close()
                moveToRelative(2.81f, 11.5f)
                lineToRelative(-6.06f, 6.06f)
                verticalLineToRelative(-4.31f)
                curveToRelative(0f, -0.97f, 0.78f, -1.75f, 1.75f, -1.75f)
                horizontalLineToRelative(4.31f)
                close()
            }
        }.build()
        return _Note24!!
    }

@Suppress("ObjectPropertyName")
private var _Note24: ImageVector? = null
