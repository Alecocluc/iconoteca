package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Brain24: ImageVector
    get() {
        if (_Brain24 != null) {
            return _Brain24!!
        }
        _Brain24 = ImageVector.Builder(
            name = "Brain24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 2f)
                curveToRelative(0.64f, 0f, 1.24f, 0.19f, 1.75f, 0.51f)
                verticalLineToRelative(18.74f)
                arcToRelative(3.74f, 3.74f, 0f, false, true, -5.88f, -2.05f)
                arcTo(4f, 4f, 0f, false, true, 2f, 15.25f)
                verticalLineTo(15f)
                arcToRelative(4f, 4f, 0f, false, true, 2.2f, -3.57f)
                arcToRelative(3.86f, 3.86f, 0f, false, true, 2.08f, -6.64f)
                arcTo(3.25f, 3.25f, 0f, false, true, 9.5f, 2f)
                close()
                moveToRelative(5f, 0f)
                curveToRelative(1.64f, 0f, 3f, 1.22f, 3.22f, 2.8f)
                arcToRelative(3.88f, 3.88f, 0f, false, true, 2.08f, 6.63f)
                arcTo(4f, 4f, 0f, false, true, 22f, 15f)
                verticalLineToRelative(0.25f)
                arcToRelative(4f, 4f, 0f, false, true, -3.37f, 3.95f)
                arcToRelative(3.77f, 3.77f, 0f, false, true, -5.88f, 2.05f)
                verticalLineTo(2.5f)
                curveToRelative(0.5f, -0.32f, 1.1f, -0.51f, 1.75f, -0.51f)
                close()
            }
        }.build()
        return _Brain24!!
    }

@Suppress("ObjectPropertyName")
private var _Brain24: ImageVector? = null
