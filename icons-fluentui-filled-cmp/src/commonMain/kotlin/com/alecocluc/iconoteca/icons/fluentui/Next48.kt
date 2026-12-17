package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Next48: ImageVector
    get() {
        if (_Next48 != null) {
            return _Next48!!
        }
        _Next48 = ImageVector.Builder(
            name = "Next48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(40.75f, 6f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(33.5f)
                arcToRelative(1.25f, 1.25f, 0f, false, false, 2.5f, 0f)
                verticalLineTo(7.25f)
                curveTo(42f, 6.56f, 41.44f, 6f, 40.75f, 6f)
                close()
                moveTo(6f, 9.26f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 5.09f, -2.68f)
                lineToRelative(21.5f, 14.74f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, 5.36f)
                lineTo(11.1f, 41.42f)
                arcTo(3.25f, 3.25f, 0f, false, true, 6f, 38.74f)
                verticalLineTo(9.26f)
                close()
            }
        }.build()
        return _Next48!!
    }

@Suppress("ObjectPropertyName")
private var _Next48: ImageVector? = null
