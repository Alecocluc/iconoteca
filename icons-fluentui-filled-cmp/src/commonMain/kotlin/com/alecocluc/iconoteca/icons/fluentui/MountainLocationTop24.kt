package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.MountainLocationTop24: ImageVector
    get() {
        if (_MountainLocationTop24 != null) {
            return _MountainLocationTop24!!
        }
        _MountainLocationTop24 = ImageVector.Builder(
            name = "MountainLocationTop24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(15f, 4.34f)
                curveToRelative(0f, 1.13f, -1.38f, 3.12f, -2.26f, 4.3f)
                curveToRelative(-0.38f, 0.49f, -1.1f, 0.49f, -1.48f, 0f)
                arcTo(24.68f, 24.68f, 0f, false, true, 10f, 6.8f)
                curveToRelative(-0.55f, -0.9f, -1f, -1.83f, -1f, -2.47f)
                curveTo(9f, 2.7f, 10.34f, 1f, 12f, 1f)
                reflectiveCurveToRelative(3f, 1.69f, 3f, 3.34f)
                close()
                moveToRelative(-3.87f, 0.88f)
                arcToRelative(1.5f, 1.5f, 0f, false, false, 1.74f, 0f)
                arcToRelative(1.5f, 1.5f, 0f, true, false, -1.74f, 0f)
                close()
                moveToRelative(-5.05f, 6.6f)
                lineToRelative(3.68f, -3.56f)
                curveToRelative(-0.28f, -0.4f, -0.57f, -0.85f, -0.83f, -1.29f)
                lineTo(3f, 12.72f)
                arcTo(3.25f, 3.25f, 0f, false, false, 2f, 15.06f)
                verticalLineToRelative(3.69f)
                curveTo(2f, 19.99f, 3f, 21f, 4.25f, 21f)
                horizontalLineToRelative(15.5f)
                curveToRelative(1.24f, 0f, 2.25f, -1f, 2.25f, -2.25f)
                verticalLineToRelative(-3.69f)
                curveToRelative(0f, -0.88f, -0.36f, -1.72f, -0.99f, -2.34f)
                lineToRelative(-5.94f, -5.75f)
                curveToRelative(-0.26f, 0.44f, -0.55f, 0.88f, -0.83f, 1.29f)
                lineToRelative(2.08f, 2.01f)
                curveToRelative(-0.7f, 0.09f, -1.38f, 0.26f, -2.02f, 0.47f)
                curveToRelative(-0.68f, 0.22f, -1.38f, 0.5f, -2.04f, 0.78f)
                lineToRelative(-1.1f, 0.44f)
                curveToRelative(-0.98f, 0.37f, -1.88f, 0.61f, -2.78f, 0.58f)
                arcToRelative(4.7f, 4.7f, 0f, false, true, -2.3f, -0.72f)
                close()
            }
        }.build()
        return _MountainLocationTop24!!
    }

@Suppress("ObjectPropertyName")
private var _MountainLocationTop24: ImageVector? = null
