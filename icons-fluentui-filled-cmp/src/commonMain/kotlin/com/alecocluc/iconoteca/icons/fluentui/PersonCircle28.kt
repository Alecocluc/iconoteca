package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonCircle28: ImageVector
    get() {
        if (_PersonCircle28 != null) {
            return _PersonCircle28!!
        }
        _PersonCircle28 = ImageVector.Builder(
            name = "PersonCircle28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(14f, 2f)
                arcToRelative(12f, 12f, 0f, true, false, 0f, 24f)
                arcToRelative(12f, 12f, 0f, false, false, 0f, -24f)
                close()
                moveToRelative(0f, 19.5f)
                curveToRelative(-3.31f, 0f, -6f, -2.14f, -6f, -5.36f)
                curveToRelative(0f, -1.18f, 0.96f, -2.14f, 2.14f, -2.14f)
                horizontalLineToRelative(7.72f)
                curveToRelative(1.18f, 0f, 2.14f, 0.96f, 2.14f, 2.14f)
                curveToRelative(0f, 3.22f, -2.69f, 5.36f, -6f, 5.36f)
                close()
                moveToRelative(0f, -9f)
                arcTo(3.25f, 3.25f, 0f, true, true, 14f, 6f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, 0f, 6.5f)
                close()
            }
        }.build()
        return _PersonCircle28!!
    }

@Suppress("ObjectPropertyName")
private var _PersonCircle28: ImageVector? = null
