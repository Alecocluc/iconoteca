package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Filled.Merge20: ImageVector
    get() {
        if (_Merge20 != null) {
            return _Merge20!!
        }
        _Merge20 = ImageVector.Builder(
            name = "Merge20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(3f, 5.75f)
                curveToRelative(0f, -0.41f, 0.34f, -0.75f, 0.75f, -0.75f)
                horizontalLineToRelative(1.76f)
                curveToRelative(1f, 0f, 1.95f, 0.4f, 2.65f, 1.1f)
                lineToRelative(2.5f, 2.5f)
                curveToRelative(0.41f, 0.41f, 0.99f, 0.65f, 1.58f, 0.65f)
                horizontalLineToRelative(3.2f)
                lineToRelative(-2.97f, -2.97f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 1.06f, -1.06f)
                lineToRelative(4.25f, 4.25f)
                curveToRelative(0.3f, 0.3f, 0.3f, 0.77f, 0f, 1.06f)
                lineToRelative(-4.25f, 4.25f)
                arcToRelative(0.75f, 0.75f, 0f, true, true, -1.06f, -1.06f)
                lineToRelative(2.97f, -2.97f)
                horizontalLineToRelative(-3.2f)
                curveToRelative(-0.6f, 0f, -1.17f, 0.24f, -1.59f, 0.66f)
                lineToRelative(-2.5f, 2.5f)
                curveTo(7.46f, 14.6f, 6.5f, 15f, 5.52f, 15f)
                horizontalLineTo(3.75f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, -1.5f)
                horizontalLineToRelative(1.76f)
                curveToRelative(0.6f, 0f, 1.17f, -0.24f, 1.59f, -0.66f)
                lineToRelative(2.5f, -2.5f)
                curveToRelative(0.12f, -0.12f, 0.25f, -0.23f, 0.4f, -0.34f)
                curveToRelative(-0.15f, -0.1f, -0.28f, -0.22f, -0.4f, -0.35f)
                lineToRelative(-2.5f, -2.5f)
                curveToRelative(-0.42f, -0.41f, -1f, -0.65f, -1.6f, -0.65f)
                horizontalLineTo(3.76f)
                arcTo(0.75f, 0.75f, 0f, false, true, 3f, 5.75f)
                close()
            }
        }.build()
        return _Merge20!!
    }

@Suppress("ObjectPropertyName")
private var _Merge20: ImageVector? = null
