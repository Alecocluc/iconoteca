package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.PersonSwap24: ImageVector
    get() {
        if (_PersonSwap24 != null) {
            return _PersonSwap24!!
        }
        _PersonSwap24 = ImageVector.Builder(
            name = "PersonSwap24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15.75f, 14f)
                curveToRelative(0.98f, 0f, 1.82f, 0.62f, 2.12f, 1.5f)
                horizontalLineTo(4.25f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -0.75f, 0.75f)
                verticalLineToRelative(0.57f)
                curveToRelative(0f, 0.54f, 0.2f, 1.06f, 0.54f, 1.46f)
                curveTo(5.29f, 19.75f, 7.26f, 20.5f, 10f, 20.5f)
                horizontalLineToRelative(0.16f)
                curveToRelative(0.09f, 0.18f, 0.2f, 0.35f, 0.35f, 0.5f)
                lineToRelative(0.94f, 0.93f)
                curveToRelative(-0.47f, 0.05f, -0.95f, 0.07f, -1.45f, 0.07f)
                curveToRelative(-3.15f, 0f, -5.54f, -0.9f, -7.1f, -2.74f)
                arcToRelative(3.75f, 3.75f, 0f, false, true, -0.9f, -2.44f)
                verticalLineToRelative(-0.57f)
                curveTo(2f, 15f, 3f, 14f, 4.25f, 14f)
                horizontalLineToRelative(11.5f)
                close()
                moveTo(10f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
                moveToRelative(0f, 1.5f)
                arcToRelative(3.5f, 3.5f, 0f, true, false, 0f, 7f)
                arcToRelative(3.5f, 3.5f, 0f, false, false, 0f, -7f)
                close()
                moveToRelative(4.78f, 14.28f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, -1.06f, -1.06f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, 1.06f)
                lineToRelative(2.5f, 2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, -1.06f)
                lineToRelative(-1.22f, -1.22f)
                horizontalLineToRelative(6.88f)
                lineToRelative(-1.22f, 1.22f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 1.06f, 1.06f)
                lineToRelative(2.5f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, false, 0f, -1.06f)
                lineToRelative(-2.5f, -2.5f)
                arcToRelative(0.75f, 0.75f, 0f, true, false, -1.06f, 1.06f)
                lineTo(20.44f, 19f)
                horizontalLineToRelative(-6.88f)
                lineToRelative(1.22f, -1.22f)
                close()
            }
        }.build()
        return _PersonSwap24!!
    }

@Suppress("ObjectPropertyName")
private var _PersonSwap24: ImageVector? = null
