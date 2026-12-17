package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TreeDeciduous20: ImageVector
    get() {
        if (_TreeDeciduous20 != null) {
            return _TreeDeciduous20!!
        }
        _TreeDeciduous20 = ImageVector.Builder(
            name = "TreeDeciduous20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, -3.39f, 2.61f)
                arcTo(3.5f, 3.5f, 0f, false, false, 4.05f, 8.6f)
                arcTo(3.5f, 3.5f, 0f, false, false, 6f, 15f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(1.75f)
                curveToRelative(0f, 0.69f, 0.56f, 1.25f, 1.25f, 1.25f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(15f)
                horizontalLineToRelative(2f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 1.95f, -6.4f)
                arcToRelative(3.52f, 3.52f, 0f, false, false, -2.56f, -3.99f)
                arcTo(3.5f, 3.5f, 0f, false, false, 10f, 2f)
                close()
                moveTo(9f, 15f)
                horizontalLineToRelative(2f)
                verticalLineToRelative(1.75f)
                curveToRelative(0f, 0.14f, -0.11f, 0.25f, -0.25f, 0.25f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(0.25f, 0.25f, 0f, false, true, -0.25f, -0.25f)
                verticalLineTo(15f)
                close()
            }
        }.build()
        return _TreeDeciduous20!!
    }

@Suppress("ObjectPropertyName")
private var _TreeDeciduous20: ImageVector? = null
