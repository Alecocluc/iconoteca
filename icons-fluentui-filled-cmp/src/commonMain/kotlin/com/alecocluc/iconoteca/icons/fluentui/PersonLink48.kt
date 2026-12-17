package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonLink48: ImageVector
    get() {
        if (_PersonLink48 != null) {
            return _PersonLink48!!
        }
        _PersonLink48 = ImageVector.Builder(
            name = "PersonLink48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(24f, 4f)
                arcToRelative(10f, 10f, 0f, true, false, 0f, 20f)
                arcToRelative(10f, 10f, 0f, false, false, 0f, -20f)
                close()
                moveTo(12.25f, 28f)
                arcTo(4.25f, 4.25f, 0f, false, false, 8f, 32.25f)
                verticalLineTo(33f)
                curveToRelative(0f, 3.76f, 1.94f, 6.57f, 4.92f, 8.38f)
                curveToRelative(2.73f, 1.66f, 6.33f, 2.5f, 10.21f, 2.6f)
                arcTo(8.4f, 8.4f, 0f, false, true, 22f, 39.76f)
                arcToRelative(8.13f, 8.13f, 0f, false, true, 8f, -8.25f)
                horizontalLineToRelative(9.93f)
                arcToRelative(4.25f, 4.25f, 0f, false, false, -4.18f, -3.5f)
                horizontalLineToRelative(-23.5f)
                close()
                moveTo(24f, 39.75f)
                curveToRelative(0f, -3.45f, 2.8f, -6.25f, 6.25f, -6.25f)
                horizontalLineToRelative(1.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(3.75f, 3.75f, 0f, true, false, 0f, 7.5f)
                horizontalLineToRelative(1.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-1.5f)
                arcTo(6.25f, 6.25f, 0f, false, true, 24f, 39.75f)
                close()
                moveToRelative(22f, 0f)
                curveToRelative(0f, -3.45f, -2.8f, -6.25f, -6.25f, -6.25f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(1.5f)
                arcToRelative(3.75f, 3.75f, 0f, true, true, 0f, 7.5f)
                horizontalLineToRelative(-1.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, false, 0f, 2.5f)
                horizontalLineToRelative(1.5f)
                curveTo(43.2f, 46f, 46f, 43.2f, 46f, 39.75f)
                close()
                moveToRelative(-17f, 0f)
                curveToRelative(0f, -0.69f, 0.56f, -1.25f, 1.25f, -1.25f)
                horizontalLineToRelative(9.5f)
                arcToRelative(1.25f, 1.25f, 0f, true, true, 0f, 2.5f)
                horizontalLineToRelative(-9.5f)
                curveToRelative(-0.69f, 0f, -1.25f, -0.56f, -1.25f, -1.25f)
                close()
            }
        }.build()
        return _PersonLink48!!
    }

@Suppress("ObjectPropertyName")
private var _PersonLink48: ImageVector? = null
