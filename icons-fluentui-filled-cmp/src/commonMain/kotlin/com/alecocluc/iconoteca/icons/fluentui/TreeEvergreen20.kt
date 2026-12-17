package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.TreeEvergreen20: ImageVector
    get() {
        if (_TreeEvergreen20 != null) {
            return _TreeEvergreen20!!
        }
        _TreeEvergreen20 = ImageVector.Builder(
            name = "TreeEvergreen20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.62f, 2.21f)
                arcToRelative(1f, 1f, 0f, false, false, -1.24f, 0f)
                lineToRelative(-3.3f, 2.61f)
                arcTo(1.5f, 1.5f, 0f, false, false, 6f, 7.14f)
                lineToRelative(-1.46f, 1.2f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0.51f, 2.6f)
                lineToRelative(-1.59f, 1.48f)
                arcTo(1.49f, 1.49f, 0f, false, false, 4.5f, 15f)
                horizontalLineTo(8f)
                verticalLineToRelative(1.75f)
                curveToRelative(0f, 0.69f, 0.57f, 1.25f, 1.26f, 1.25f)
                horizontalLineToRelative(1.5f)
                curveToRelative(0.69f, 0f, 1.25f, -0.56f, 1.25f, -1.25f)
                verticalLineTo(15f)
                horizontalLineToRelative(3.5f)
                curveToRelative(1.35f, 0f, 2f, -1.66f, 1.02f, -2.58f)
                lineToRelative(-1.59f, -1.48f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0.52f, -2.6f)
                lineToRelative(-1.47f, -1.2f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, -0.05f, -2.32f)
                lineToRelative(-3.31f, -2.6f)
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
        return _TreeEvergreen20!!
    }

@Suppress("ObjectPropertyName")
private var _TreeEvergreen20: ImageVector? = null
