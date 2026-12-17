package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.DualScreenClosedAlert20: ImageVector
    get() {
        if (_DualScreenClosedAlert20 != null) {
            return _DualScreenClosedAlert20!!
        }
        _DualScreenClosedAlert20 = ImageVector.Builder(
            name = "DualScreenClosedAlert20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10.5f, 5f)
                arcToRelative(3f, 3f, 0f, false, true, 6f, 0f)
                verticalLineToRelative(2f)
                lineToRelative(1.32f, 1.12f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.32f, 0.88f)
                horizontalLineToRelative(-8f)
                arcToRelative(0.5f, 0.5f, 0f, false, true, -0.32f, -0.88f)
                lineTo(10.5f, 7f)
                verticalLineTo(5f)
                close()
                moveToRelative(3f, 6f)
                arcToRelative(1.5f, 1.5f, 0f, false, true, -1.42f, -1f)
                horizontalLineToRelative(2.83f)
                curveToRelative(-0.2f, 0.58f, -0.76f, 1f, -1.41f, 1f)
                close()
                moveTo(6f, 6f)
                horizontalLineToRelative(3.5f)
                verticalLineTo(5f)
                horizontalLineTo(6f)
                arcToRelative(1f, 1f, 0f, false, false, -1f, 1f)
                verticalLineToRelative(10f)
                arcToRelative(1f, 1f, 0f, false, false, 1f, 1f)
                horizontalLineToRelative(6f)
                arcToRelative(2f, 2f, 0f, false, false, 2f, -2f)
                verticalLineToRelative(-3.05f)
                arcToRelative(2.52f, 2.52f, 0f, false, true, -1f, 0f)
                verticalLineTo(15f)
                arcToRelative(1f, 1f, 0f, false, true, -1f, 1f)
                horizontalLineTo(6f)
                verticalLineTo(6f)
                close()
            }
        }.build()
        return _DualScreenClosedAlert20!!
    }

@Suppress("ObjectPropertyName")
private var _DualScreenClosedAlert20: ImageVector? = null
