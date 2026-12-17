package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.PersonSwap24: ImageVector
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
                curveTo(17f, 14f, 18f, 15f, 18f, 16.25f)
                verticalLineToRelative(0.91f)
                curveToRelative(0f, 0.29f, -0.04f, 0.57f, -0.13f, 0.84f)
                horizontalLineToRelative(-2.03f)
                arcTo(1.75f, 1.75f, 0f, false, false, 13f, 16.02f)
                lineToRelative(-2.5f, 2.5f)
                arcToRelative(1.75f, 1.75f, 0f, false, false, 0f, 2.48f)
                lineToRelative(0.94f, 0.93f)
                curveToRelative(-0.47f, 0.05f, -0.95f, 0.07f, -1.45f, 0.07f)
                curveToRelative(-3.42f, 0f, -5.95f, -1.07f, -7.49f, -3.24f)
                arcToRelative(2.75f, 2.75f, 0f, false, true, -0.51f, -1.6f)
                verticalLineToRelative(-0.91f)
                curveTo(2f, 15f, 3f, 14f, 4.25f, 14f)
                horizontalLineToRelative(11.5f)
                close()
                moveTo(10f, 2f)
                arcToRelative(5f, 5f, 0f, true, true, 0f, 10f)
                arcToRelative(5f, 5f, 0f, false, true, 0f, -10f)
                close()
                moveToRelative(4.78f, 15.78f)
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
