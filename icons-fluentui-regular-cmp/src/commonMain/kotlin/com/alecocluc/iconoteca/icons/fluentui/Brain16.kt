package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Brain16: ImageVector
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
                moveTo(9.75f, 1f)
                curveToRelative(1.17f, 0f, 2.14f, 0.9f, 2.24f, 2.05f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, 1.18f, 4.3f)
                arcToRelative(2.96f, 2.96f, 0f, false, true, -0.2f, 5.54f)
                arcTo(2.5f, 2.5f, 0f, false, true, 10.5f, 15f)
                horizontalLineToRelative(-0.25f)
                curveToRelative(-0.93f, 0f, -1.75f, -0.46f, -2.25f, -1.17f)
                curveToRelative(-0.5f, 0.7f, -1.32f, 1.17f, -2.25f, 1.17f)
                horizontalLineTo(5.5f)
                arcToRelative(2.5f, 2.5f, 0f, false, true, -2.47f, -2.11f)
                arcToRelative(2.96f, 2.96f, 0f, false, true, -0.2f, -5.54f)
                arcTo(2.49f, 2.49f, 0f, false, true, 4f, 3.05f)
                arcTo(2.25f, 2.25f, 0f, false, true, 8f, 1.84f)
                arcTo(2.25f, 2.25f, 0f, false, true, 9.75f, 1f)
                close()
                moveToRelative(-3.5f, 1f)
                curveTo(5.56f, 2f, 5f, 2.56f, 5f, 3.25f)
                verticalLineToRelative(0.25f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, 0.5f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, 0f, 3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.08f, 1f)
                lineToRelative(-0.94f, 0.15f)
                arcToRelative(1.96f, 1.96f, 0f, false, false, -0.16f, 3.83f)
                lineToRelative(0.14f, 0.03f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.38f, 0.49f)
                curveToRelative(0f, 0.83f, 0.67f, 1.5f, 1.5f, 1.5f)
                horizontalLineToRelative(0.25f)
                curveToRelative(0.97f, 0f, 1.75f, -0.78f, 1.75f, -1.75f)
                verticalLineToRelative(-9f)
                curveTo(7.5f, 2.56f, 6.94f, 2f, 6.25f, 2f)
                close()
                moveToRelative(3.5f, 0f)
                curveToRelative(-0.69f, 0f, -1.25f, 0.56f, -1.25f, 1.25f)
                verticalLineToRelative(9f)
                curveToRelative(0f, 0.97f, 0.78f, 1.75f, 1.75f, 1.75f)
                horizontalLineToRelative(0.25f)
                curveToRelative(0.83f, 0f, 1.5f, -0.67f, 1.5f, -1.5f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, 0.38f, -0.49f)
                lineToRelative(0.14f, -0.03f)
                arcToRelative(1.96f, 1.96f, 0f, false, false, -0.16f, -3.83f)
                lineTo(11.42f, 8f)
                arcTo(0.5f, 0.5f, 0f, false, true, 11.5f, 7f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 0f, -3f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.5f, -0.5f)
                verticalLineToRelative(-0.25f)
                curveTo(11f, 2.56f, 10.44f, 2f, 9.75f, 2f)
                close()
            }
        }.build()
        return _Brain16!!
    }

@Suppress("ObjectPropertyName")
private var _Brain16: ImageVector? = null
