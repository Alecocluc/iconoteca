package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Brain16: ImageVector
    get() {
        if (_Brain16 != null) {
            return _Brain16!!
        }
        _Brain16 = ImageVector.Builder(
            name = "Brain16",
            defaultWidth = 16.dp,
            defaultHeight = 16.dp,
            viewportWidth = 16f,
            viewportHeight = 16f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(6.25f, 1f)
                curveToRelative(0.46f, 0f, 0.9f, 0.14f, 1.25f, 0.38f)
                verticalLineToRelative(12.99f)
                curveToRelative(-0.48f, 0.4f, -1.08f, 0.63f, -1.75f, 0.63f)
                horizontalLineTo(5.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.47f, -2.11f)
                arcToRelative(2.96f, 2.96f, 0f, false, true, -0.2f, -5.54f)
                arcTo(2.49f, 2.49f, 0f, false, true, 4f, 3.05f)
                arcTo(2.25f, 2.25f, 0f, false, true, 6.25f, 1f)
                close()
                moveToRelative(3.5f, 0f)
                curveToRelative(1.17f, 0f, 2.14f, 0.9f, 2.24f, 2.05f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.18f, 4.3f)
                arcToRelative(2.96f, 2.96f, 0f, false, true, -0.2f, 5.54f)
                arcTo(2.5f, 2.5f, 0f, false, true, 10.5f, 15f)
                horizontalLineToRelative(-0.25f)
                curveToRelative(-0.67f, 0f, -1.27f, -0.24f, -1.75f, -0.63f)
                verticalLineTo(1.38f)
                curveToRelative(0.36f, -0.24f, 0.79f, -0.38f, 1.25f, -0.38f)
                close()
            }
        }.build()
        return _Brain16!!
    }

@Suppress("ObjectPropertyName")
private var _Brain16: ImageVector? = null
