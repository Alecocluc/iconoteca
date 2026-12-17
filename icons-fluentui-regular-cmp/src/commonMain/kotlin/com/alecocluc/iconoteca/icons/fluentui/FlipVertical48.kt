package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.FlipVertical48: ImageVector
    get() {
        if (_FlipVertical48 != null) {
            return _FlipVertical48!!
        }
        _FlipVertical48 = ImageVector.Builder(
            name = "FlipVertical48",
            defaultWidth = 48.dp,
            defaultHeight = 48.dp,
            viewportWidth = 48f,
            viewportHeight = 48f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(39.42f, 4.2f)
                curveToRelative(0.36f, 0.23f, 0.58f, 0.62f, 0.58f, 1.05f)
                verticalLineToRelative(15.5f)
                curveToRelative(0f, 0.69f, -0.56f, 1.25f, -1.25f, 1.25f)
                horizontalLineTo(5.25f)
                arcToRelative(1.25f, 1.25f, 0f, false, true, -0.52f, -2.38f)
                lineToRelative(33.5f, -15.5f)
                curveToRelative(0.38f, -0.18f, 0.83f, -0.15f, 1.2f, 0.08f)
                close()
                moveToRelative(-28.5f, 15.3f)
                horizontalLineTo(37.5f)
                verticalLineTo(7.2f)
                lineTo(10.93f, 19.5f)
                close()
                moveTo(40f, 43f)
                arcToRelative(1f, 1f, 0f, false, true, -1.43f, 0.9f)
                lineToRelative(-34f, -16f)
                arcTo(1f, 1f, 0f, false, true, 5f, 26f)
                horizontalLineToRelative(34f)
                arcToRelative(1f, 1f, 0f, false, true, 1f, 1f)
                verticalLineToRelative(16f)
                close()
            }
        }.build()
        return _FlipVertical48!!
    }

@Suppress("ObjectPropertyName")
private var _FlipVertical48: ImageVector? = null
