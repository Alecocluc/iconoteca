package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Pi24: ImageVector
    get() {
        if (_Pi24 != null) {
            return _Pi24!!
        }
        _Pi24 = ImageVector.Builder(
            name = "Pi24",
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(2.5f, 6.75f)
                arcTo(2.75f, 2.75f, 0f, false, true, 5.25f, 4f)
                horizontalLineToRelative(15f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0f, 1.5f)
                horizontalLineTo(17f)
                verticalLineToRelative(11.45f)
                curveToRelative(0f, 1.21f, 1.2f, 2.06f, 2.34f, 1.65f)
                lineToRelative(0.16f, -0.06f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, 0.5f, 1.42f)
                lineToRelative(-0.16f, 0.05f)
                arcToRelative(3.25f, 3.25f, 0f, false, true, -4.34f, -3.06f)
                verticalLineTo(5.5f)
                horizontalLineToRelative(-6f)
                arcToRelative(56.9f, 56.9f, 0f, false, true, -0.25f, 4.53f)
                curveToRelative(-0.25f, 2.87f, -0.76f, 6.5f, -1.8f, 9.47f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.4f, -0.5f)
                arcToRelative(40.07f, 40.07f, 0f, false, false, 1.7f, -9.1f)
                arcTo(67.9f, 67.9f, 0f, false, false, 8f, 5.5f)
                horizontalLineTo(5.25f)
                curveTo(4.56f, 5.5f, 4f, 6.06f, 4f, 6.75f)
                verticalLineToRelative(0.5f)
                arcToRelative(0.75f, 0.75f, 0f, false, true, -1.5f, 0f)
                verticalLineToRelative(-0.5f)
                close()
            }
        }.build()
        return _Pi24!!
    }

@Suppress("ObjectPropertyName")
private var _Pi24: ImageVector? = null
