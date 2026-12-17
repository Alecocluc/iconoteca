package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.People28: ImageVector
    get() {
        if (_People28 != null) {
            return _People28!!
        }
        _People28 = ImageVector.Builder(
            name = "People28",
            defaultWidth = 28.dp,
            defaultHeight = 28.dp,
            viewportWidth = 28f,
            viewportHeight = 28f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(9.5f, 14f)
                arcToRelative(4.5f, 4.5f, 0f, true, false, 0f, -9f)
                arcToRelative(4.5f, 4.5f, 0f, false, false, 0f, 9f)
                close()
                moveToRelative(7.6f, 7.62f)
                curveToRelative(0.76f, 0.23f, 1.71f, 0.38f, 2.9f, 0.38f)
                curveToRelative(6f, 0f, 6f, -3.75f, 6f, -3.75f)
                curveToRelative(0f, -1.24f, -1f, -2.25f, -2.25f, -2.25f)
                horizontalLineToRelative(-6.66f)
                curveToRelative(0.56f, 0.58f, 0.9f, 1.38f, 0.9f, 2.25f)
                verticalLineToRelative(0.56f)
                arcToRelative(2.95f, 2.95f, 0f, false, true, -0.01f, 0.32f)
                curveToRelative(-0.03f, 0.2f, -0.06f, 0.45f, -0.14f, 0.75f)
                curveToRelative(-0.12f, 0.48f, -0.34f, 1.1f, -0.74f, 1.74f)
                close()
                moveToRelative(6.4f, -11.12f)
                arcToRelative(3.5f, 3.5f, 0f, true, true, -7f, 0f)
                arcToRelative(3.5f, 3.5f, 0f, false, true, 7f, 0f)
                close()
                moveTo(2f, 18.25f)
                curveTo(2f, 17.01f, 3f, 16f, 4.25f, 16f)
                horizontalLineToRelative(10.5f)
                curveToRelative(1.24f, 0f, 2.25f, 1f, 2.25f, 2.25f)
                verticalLineToRelative(0.5f)
                reflectiveCurveTo(17f, 24f, 9.5f, 24f)
                reflectiveCurveTo(2f, 18.75f, 2f, 18.75f)
                verticalLineToRelative(-0.5f)
                close()
            }
        }.build()
        return _People28!!
    }

@Suppress("ObjectPropertyName")
private var _People28: ImageVector? = null
