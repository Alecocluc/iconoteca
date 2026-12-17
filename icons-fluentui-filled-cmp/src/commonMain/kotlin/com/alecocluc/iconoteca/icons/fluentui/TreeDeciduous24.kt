package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TreeDeciduous24: ImageVector
    get() {
        if (_TreeDeciduous24 != null) {
            return _TreeDeciduous24!!
        }
        _TreeDeciduous24 = ImageVector.Builder(
            name = "TreeDeciduous24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(8f, 4.82f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 8f, 0f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, 3.37f, 5.24f)
                arcTo(4.25f, 4.25f, 0f, false, true, 17.5f, 18f)
                horizontalLineToRelative(-3f)
                verticalLineToRelative(2.25f)
                curveToRelative(0f, 0.97f, -0.78f, 1.75f, -1.75f, 1.75f)
                horizontalLineToRelative(-1.5f)
                curveToRelative(-0.97f, 0f, -1.75f, -0.78f, -1.75f, -1.75f)
                verticalLineTo(18f)
                horizontalLineToRelative(-3f)
                curveToRelative(-0.06f, 0f, -0.12f, 0f, -0.18f, -0.02f)
                arcToRelative(4.25f, 4.25f, 0f, false, true, -1.69f, -7.92f)
                arcTo(4.26f, 4.26f, 0f, false, true, 8f, 4.82f)
                close()
                moveTo(11f, 18f)
                verticalLineToRelative(2.25f)
                curveToRelative(0f, 0.14f, 0.11f, 0.25f, 0.25f, 0.25f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.14f, 0f, 0.25f, -0.11f, 0.25f, -0.25f)
                verticalLineTo(18f)
                horizontalLineToRelative(-2f)
                close()
            }
        }.build()
        return _TreeDeciduous24!!
    }

@Suppress("ObjectPropertyName")
private var _TreeDeciduous24: ImageVector? = null
