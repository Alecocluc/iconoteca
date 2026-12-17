package com.alecocluc.iconoteca.icons.fluentui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

public val FluentIcons.Regular.Blur20: ImageVector
    get() {
        if (_Blur20 != null) {
            return _Blur20!!
        }
        _Blur20 = ImageVector.Builder(
            name = "Blur20",
            defaultWidth = 20.dp,
            defaultHeight = 20.dp,
            viewportWidth = 20f,
            viewportHeight = 20f,
        ).apply {
            path(
                fill = SolidColor(Color(0xFF000000)),
            ) {
                moveTo(10f, 2f)
                arcToRelative(8f, 8f, 0f, true, false, 5.3f, 14f)
                horizontalLineTo(10f)
                verticalLineToRelative(1f)
                arcToRelative(7f, 7f, 0f, true, true, 0f, -14f)
                horizontalLineToRelative(3.88f)
                arcTo(7.96f, 7.96f, 0f, false, false, 10f, 2f)
                close()
                moveToRelative(0f, 2f)
                horizontalLineToRelative(5.3f)
                curveToRelative(0.34f, 0.3f, 0.66f, 0.64f, 0.95f, 1f)
                horizontalLineTo(10f)
                verticalLineTo(4f)
                close()
                moveToRelative(6.93f, 2f)
                horizontalLineTo(10f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(7.42f)
                curveToRelative(-0.14f, -0.35f, -0.3f, -0.68f, -0.49f, -1f)
                close()
                moveTo(10f, 8f)
                horizontalLineToRelative(7.75f)
                curveToRelative(0.08f, 0.33f, 0.15f, 0.66f, 0.19f, 1f)
                horizontalLineTo(10f)
                verticalLineTo(8f)
                close()
                moveToRelative(8f, 2f)
                horizontalLineToRelative(-8f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(7.94f)
                curveToRelative(0.04f, -0.33f, 0.06f, -0.66f, 0.06f, -1f)
                close()
                moveToRelative(-8f, 2f)
                horizontalLineToRelative(7.75f)
                curveToRelative(-0.09f, 0.34f, -0.2f, 0.68f, -0.33f, 1f)
                horizontalLineTo(10f)
                verticalLineToRelative(-1f)
                close()
                moveToRelative(6.93f, 2f)
                horizontalLineTo(10f)
                verticalLineToRelative(1f)
                horizontalLineToRelative(6.25f)
                arcToRelative(8f, 8f, 0f, false, false, 0.68f, -1f)
                close()
            }
        }.build()
        return _Blur20!!
    }

@Suppress("ObjectPropertyName")
private var _Blur20: ImageVector? = null
